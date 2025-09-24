import com.alibaba.fastjson.JSON;
import java.util.concurrent.Executors;
import com.alibaba.fastjson2.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.sql.PreparedStatement;
import java.time.LocalDate;
import com.alibaba.fastjson2.JSONObject;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DataAugmentationExecution 数据增强执行 Entity
 */
 class DataAugmentationExecutionEntity  implements Serializable {
    private static final long serialVersionUID = 1L;
    public DataAugmentationExecution() {}
    public DataAugmentationExecution(Character enable_pos_filtering, Character output_data_path, Date language, string task_id, int execution_timestamp, string status, float augmentation_method, Boolean augmentation_scale, Date original_data_path, string pos_tags_to_keep) {
        this.enable_pos_filtering = enable_pos_filtering;
        this.output_data_path = output_data_path;
        this.language = language;
        this.task_id = task_id;
        this.execution_timestamp = execution_timestamp;
        this.status = status;
        this.augmentation_method = augmentation_method;
        this.augmentation_scale = augmentation_scale;
        this.original_data_path = original_data_path;
        this.pos_tags_to_keep = pos_tags_to_keep;
    }
    /**
    * 是否启用词性过滤
    */
    private Character enable_pos_filtering;
    /**
    * 输出数据路径
    */
    private Character output_data_path;
    /**
    * 语言类型
    */
    private Date language;
    /**
    * 数据增强任务ID
    */
    private string task_id;
    /**
    * 执行时间戳
    */
    private int execution_timestamp;
    /**
    * 任务状态
    */
    private string status;
    /**
    * 增强方法
    */
    private float augmentation_method;
    /**
    * 增强倍率
    */
    private Boolean augmentation_scale;
    /**
    * 原始数据路径
    */
    private Date original_data_path;
    /**
    * 词性保留列表
    */
    private string pos_tags_to_keep;
    public Character getEnable_pos_filtering(){
        return enable_pos_filtering;
    }
    public void setEnable_pos_filtering(Character enable_pos_filtering){
        this.enable_pos_filtering = enable_pos_filtering;
    }
    public Character getOutput_data_path(){
        return output_data_path;
    }
    public void setOutput_data_path(Character output_data_path){
        this.output_data_path = output_data_path;
    }
    public Date getLanguage(){
        return language;
    }
    public void setLanguage(Date language){
        this.language = language;
    }
    public string getTask_id(){
        return task_id;
    }
    public void setTask_id(string task_id){
        this.task_id = task_id;
    }
    public int getExecution_timestamp(){
        return execution_timestamp;
    }
    public void setExecution_timestamp(int execution_timestamp){
        this.execution_timestamp = execution_timestamp;
    }
    public string getStatus(){
        return status;
    }
    public void setStatus(string status){
        this.status = status;
    }
    public float getAugmentation_method(){
        return augmentation_method;
    }
    public void setAugmentation_method(float augmentation_method){
        this.augmentation_method = augmentation_method;
    }
    public Boolean getAugmentation_scale(){
        return augmentation_scale;
    }
    public void setAugmentation_scale(Boolean augmentation_scale){
        this.augmentation_scale = augmentation_scale;
    }
    public Date getOriginal_data_path(){
        return original_data_path;
    }
    public void setOriginal_data_path(Date original_data_path){
        this.original_data_path = original_data_path;
    }
    public string getPos_tags_to_keep(){
        return pos_tags_to_keep;
    }
    public void setPos_tags_to_keep(string pos_tags_to_keep){
        this.pos_tags_to_keep = pos_tags_to_keep;
    }
    @Override
    public String toString(Character enable_pos_filtering, Character output_data_path, Date language, string task_id, int execution_timestamp, string status, float augmentation_method, Boolean augmentation_scale, Date original_data_path, string pos_tags_to_keep){
        return "DataAugmentationExecutionEntity{" + 
        "enable_pos_filtering = '" + enable_pos_filtering + "'" +
        ",output_data_path = '" + output_data_path + "'" +
        ",language = '" + language + "'" +
        ",task_id = '" + task_id + "'" +
        ",execution_timestamp = '" + execution_timestamp + "'" +
        ",status = '" + status + "'" +
        ",augmentation_method = '" + augmentation_method + "'" +
        ",augmentation_scale = '" + augmentation_scale + "'" +
        ",original_data_path = '" + original_data_path + "'" +
        ",pos_tags_to_keep = '" + pos_tags_to_keep + "'" +
        "}";
    }
    @Override
    public boolean equals(Object o) {
        if (this == o){
            return true;
        }
        if (o == null || getClass() != o.getClass()){
            return false;
        }
        DataAugmentationExecutionEntity dataaugmentationexecutionEntity = (DataAugmentationExecutionEntity) o;
        if(dataaugmentationexecutionEntity != null){
            return id.equals(dataaugmentationexecutionEntity.id);
        }else{
            return true;
        }
    }
}