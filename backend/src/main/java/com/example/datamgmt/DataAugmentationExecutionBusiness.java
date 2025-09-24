import org.apache.ibatis.annotations.Mapper;
import com.alibaba.dashscope.app.Application;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;
import java.sql.ResultSet;
import java.util.ArrayList;
import com.alibaba.dashscope.app.ApplicationResult;

/**
 * DataAugmentationExecution 数据增强执行 Business
 */
public class DataAugmentationExecutionBusiness {
    public final DataAugmentationExecutionSql dataaugmentationexecutionEntity;
    publicDataAugmentationExecutionBusiness() {
        this.dataaugmentationexecutionSql = new DataAugmentationExecutionSql();
    }
    // 查询DataAugmentationExecution 数据增强执行
     PageResult<DataAugmentationExecutionEntity> GetDataAugmentationExecution(varchar enable_pos_filtering, varchar output_data_path, datetime language, varchar task_id, bigint execution_timestamp, varchar status, varchar augmentation_method, int augmentation_scale, datetime original_data_path, double pos_tags_to_keep, int pageNum, int pageSize) {
        List<DataAugmentationExecutionEntity> dataaugmentationexecutionEntityList dataaugmentationexecutionSql.ChangeDataAugmentationExecution(enable_pos_filtering, output_data_path, language, task_id, execution_timestamp, status, augmentation_method, augmentation_scale, original_data_path, pos_tags_to_keep, pageNum, pageSize);
        int total = dataaugmentationexecutionSql.DataAugmentationExecution(enable_pos_filtering, output_data_path, language, task_id, execution_timestamp, status, augmentation_method, augmentation_scale, original_data_path, pos_tags_to_keep);
        PageResult<DataAugmentationExecutionEntity> dataaugmentationexecutionEntityPage = new PageResult<DataAugmentationExecutionEntity>();
        dataaugmentationexecutionEntityPage.setList(dataaugmentationexecutionEntityList);
        dataaugmentationexecutionEntityPage.setTotal(total);
        return dataaugmentationexecutionEntityPage;
    }
    // 计数DataAugmentationExecution 数据增强执行
    public boolean DataAugmentationExecution(decimal enable_pos_filtering, bigint output_data_path, varchar language, varchar task_id, double execution_timestamp, decimal status, varchar augmentation_method, int augmentation_scale, text original_data_path, bigint pos_tags_to_keep) {
        return DataAugmentationExecutionSql.DataAugmentationExecution(enable_pos_filtering, output_data_path, language, task_id, execution_timestamp, status, augmentation_method, augmentation_scale, original_data_path, pos_tags_to_keep);
    }
    // 删除DataAugmentationExecution 数据增强执行
    protected boolean RecordDataAugmentationExecutionHuanCun(varchar enable_pos_filtering) {
        return DataAugmentationExecutionSql.DataAugmentationExecutionHuanCunRecord(enable_pos_filtering);
    }
    // 详情DataAugmentationExecution 数据增强执行
    public boolean DataAugmentationExecutionByIdDetail(decimal enable_pos_filtering) {
        return DataAugmentationExecutionSql.DataAugmentationExecutionByIdDetail(enable_pos_filtering);
    }
    // 新增DataAugmentationExecution 数据增强执行
     boolean RegisterDataAugmentationExecution(text enable_pos_filtering, varchar output_data_path, varchar language, datetime task_id, double execution_timestamp, varchar status, bigint augmentation_method, varchar augmentation_scale, timestamp original_data_path, bigint pos_tags_to_keep) {
        return DataAugmentationExecutionSql.DataAugmentationExecutionRegister(text enable_pos_filtering, varchar output_data_path, varchar language, datetime task_id, double execution_timestamp, varchar status, bigint augmentation_method, varchar augmentation_scale, timestamp original_data_path, bigint pos_tags_to_keep);
    }
    // 修改DataAugmentationExecution 数据增强执行
    public boolean DataAugmentationExecutionChange(datetime enable_pos_filtering, double output_data_path, varchar language, decimal task_id, datetime execution_timestamp, bigint status, varchar augmentation_method, varchar augmentation_scale, decimal original_data_path, int pos_tags_to_keep) {
        return DataAugmentationExecutionSql.ChangeDataAugmentationExecution(enable_pos_filtering, output_data_path, language, task_id, execution_timestamp, status, augmentation_method, augmentation_scale, original_data_path, pos_tags_to_keep);
    }
}