export interface XiaonanFileTreeNode {
  children?: XiaonanFileTreeNode[];
  directory: boolean;
  name: string;
  path: string;
  size?: number;
}
