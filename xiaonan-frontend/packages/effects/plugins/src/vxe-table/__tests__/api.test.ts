import { describe, expect, it } from 'vitest';

import { VxeGridApi } from '../api';

describe('VxeGridApi state synchronization', () => {
  it('retains grid options when the loading state changes', () => {
    const api = new VxeGridApi({ gridOptions: { border: true } });

    api.setLoading(true);

    expect(api.state?.gridOptions).toMatchObject({
      border: true,
      loading: true,
    });
  });

  it('toggles the search form using its latest state', () => {
    const api = new VxeGridApi();

    expect(api.toggleSearchForm()).toBe(false);
    expect(api.toggleSearchForm()).toBe(true);
    expect(api.state?.showSearchForm).toBe(true);
  });
});
