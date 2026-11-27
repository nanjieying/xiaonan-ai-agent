package cn.xiaonan.common.job.service;

import cn.xiaonan.common.job.model.JobContext;
import cn.xiaonan.common.job.model.JobResult;

/**
 * 任务分发器接口。
 *
 * @since 2026/3/24
 */
public interface JobDispatcher {

    /**
     * 按任务类型分发任务。
     */
    JobResult dispatch(JobContext context, Object payload);
}
