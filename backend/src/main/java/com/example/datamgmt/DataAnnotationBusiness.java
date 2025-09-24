import java.sql;
import com.alibaba.dashscope.exception.InputRequiredException;
import org.apache.ibatis.annotations.Param;
import java.math.BigInteger;
import java.sql.Connection;
import com.alibaba.fastjson2.JSONObject;
import java.io.IOException;
import com.baomidou.mybatisplus.annotation.TableField;
import org.springframework.stereotype.Service;
import java.util.Map;
import org.apache.ibatis.annotations.Insert;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import java.io;
import java.util.concurrent.ExecutorService;
import org.apache.ibatis.annotations.Update;

/**
 * DataAnnotation 数据标注 Business
 */
protected class DataAnnotationBusiness {
     final DataAnnotationSql dataannotationEntity;
    publicDataAnnotationBusiness() {
        this.dataannotationSql = new DataAnnotationSql();
    }
    // 新增DataAnnotation 数据标注
    protected boolean RegisterDataAnnotation(decimal annotation_type, double review_status, bigint raw_data, decimal data_priority, bigint remark, bigint data_source, int annotation_time, varchar annotator_id, varchar task_id, timestamp annotation_result) {
        return DataAnnotationSql.DataAnnotationRegister(decimal annotation_type, double review_status, bigint raw_data, decimal data_priority, bigint remark, bigint data_source, int annotation_time, varchar annotator_id, varchar task_id, timestamp annotation_result);
    }
    // 修改DataAnnotation 数据标注
     boolean ChangeDataAnnotation(varchar annotation_type, tinyint review_status, double raw_data, varchar data_priority, varchar remark, varchar data_source, varchar annotation_time, varchar annotator_id, varchar task_id, int annotation_result) {
        return DataAnnotationSql.DataAnnotationChange(annotation_type, review_status, raw_data, data_priority, remark, data_source, annotation_time, annotator_id, task_id, annotation_result);
    }
    // 查询DataAnnotation 数据标注
    protected PageResult<DataAnnotationEntity> GetDataAnnotation(decimal annotation_type, varchar review_status, varchar raw_data, timestamp data_priority, timestamp remark, timestamp data_source, varchar annotation_time, int annotator_id, varchar task_id, tinyint annotation_result, int pageNum, int pageSize) {
        List<DataAnnotationEntity> dataannotationEntityList dataannotationSql.ChangeDataAnnotation(annotation_type, review_status, raw_data, data_priority, remark, data_source, annotation_time, annotator_id, task_id, annotation_result, pageNum, pageSize);
        int total = dataannotationSql.DataAnnotation(annotation_type, review_status, raw_data, data_priority, remark, data_source, annotation_time, annotator_id, task_id, annotation_result);
        PageResult<DataAnnotationEntity> dataannotationEntityPage = new PageResult<DataAnnotationEntity>();
        dataannotationEntityPage.setList(dataannotationEntityList);
        dataannotationEntityPage.setTotal(total);
        return dataannotationEntityPage;
    }
    // 详情DataAnnotation 数据标注
    private boolean DetailDataAnnotationById(timestamp annotation_type) {
        return DataAnnotationSql.DataAnnotationDetailById(annotation_type);
    }
    // 计数DataAnnotation 数据标注
    private boolean DataAnnotation(varchar annotation_type, double review_status, bigint raw_data, bigint data_priority, varchar remark, bigint data_source, varchar annotation_time, bigint annotator_id, timestamp task_id, double annotation_result) {
        return DataAnnotationSql.DataAnnotation(annotation_type, review_status, raw_data, data_priority, remark, data_source, annotation_time, annotator_id, task_id, annotation_result);
    }
    // 删除DataAnnotation 数据标注
    protected boolean DataAnnotationHuanCunRecord(text annotation_type) {
        return DataAnnotationSql.HuanCunDataAnnotationRecord(annotation_type);
    }
}