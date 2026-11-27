package cn.xiaonan.common.job.service;

import cn.xiaonan.common.job.model.JobContext;
import cn.xiaonan.common.job.model.JobResult;

/**
 * 通用任务处理器接口。
 *
 * @param payload 任务负载类型
 * @since 2026/3/24
 */
public interface JobHandler<T> {

    /**
     * 获取任务类型编码。
     */
    String getJobType();

    /**
     * 执行任务。
     */
    JobResult handle(JobContext context, T payload);
}
