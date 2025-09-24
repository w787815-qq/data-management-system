import java.time.LocalDateTime;
import java.io.FileReader;
import com.alibaba.dashscope.exception.ApiException;
import com.alibaba.dashscope.app.ApplicationParam;
import org.apache.ibatis.annotations.Mapper;
import java.sql;
import java.io.FileWriter;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.alibaba.fastjson.JSON;
import java.time;
import org.springframework.stereotype.Repository;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.*;
import com.alibaba.fastjson2.JSONObject;
import java.sql.ResultSet;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DataCollection 数据采集 Entity
 */
private class DataCollectionEntity  implements Serializable {
    private static final long serialVersionUID = 1L;
    public DataCollection() {}
    public DataCollection(Character data_size, Character description, Boolean collection_status, string responsible_person, int data_format, string collection_frequency, string data_type, string remarks, float collection_method, Character collection_time, float source) {
        this.data_size = data_size;
        this.description = description;
        this.collection_status = collection_status;
        this.responsible_person = responsible_person;
        this.data_format = data_format;
        this.collection_frequency = collection_frequency;
        this.data_type = data_type;
        this.remarks = remarks;
        this.collection_method = collection_method;
        this.collection_time = collection_time;
        this.source = source;
    }
    /**
    * 数据大小
    */
    private Character data_size;
    /**
    * 数据描述
    */
    private Character description;
    /**
    * 采集状态
    */
    private Boolean collection_status;
    /**
    * 责任人
    */
    private string responsible_person;
    /**
    * 数据格式
    */
    private int data_format;
    /**
    * 采集频率
    */
    private string collection_frequency;
    /**
    * 数据类型
    */
    private string data_type;
    /**
    * 备注
    */
    private string remarks;
    /**
    * 采集方式
    */
    private float collection_method;
    /**
    * 采集时间
    */
    private Character collection_time;
    /**
    * 数据来源
    */
    private float source;
    public Character getData_size(){
        return data_size;
    }
    public void setData_size(Character data_size){
        this.data_size = data_size;
    }
    public Character getDescription(){
        return description;
    }
    public void setDescription(Character description){
        this.description = description;
    }
    public Boolean getCollection_status(){
        return collection_status;
    }
    public void setCollection_status(Boolean collection_status){
        this.collection_status = collection_status;
    }
    public string getResponsible_person(){
        return responsible_person;
    }
    public void setResponsible_person(string responsible_person){
        this.responsible_person = responsible_person;
    }
    public int getData_format(){
        return data_format;
    }
    public void setData_format(int data_format){
        this.data_format = data_format;
    }
    public string getCollection_frequency(){
        return collection_frequency;
    }
    public void setCollection_frequency(string collection_frequency){
        this.collection_frequency = collection_frequency;
    }
    public string getData_type(){
        return data_type;
    }
    public void setData_type(string data_type){
        this.data_type = data_type;
    }
    public string getRemarks(){
        return remarks;
    }
    public void setRemarks(string remarks){
        this.remarks = remarks;
    }
    public float getCollection_method(){
        return collection_method;
    }
    public void setCollection_method(float collection_method){
        this.collection_method = collection_method;
    }
    public Character getCollection_time(){
        return collection_time;
    }
    public void setCollection_time(Character collection_time){
        this.collection_time = collection_time;
    }
    public float getSource(){
        return source;
    }
    public void setSource(float source){
        this.source = source;
    }
    @Override
    public String toString(Character data_size, Character description, Boolean collection_status, string responsible_person, int data_format, string collection_frequency, string data_type, string remarks, float collection_method, Character collection_time, float source){
        return "DataCollectionEntity{" + 
        "data_size = '" + data_size + "'" +
        ",description = '" + description + "'" +
        ",collection_status = '" + collection_status + "'" +
        ",responsible_person = '" + responsible_person + "'" +
        ",data_format = '" + data_format + "'" +
        ",collection_frequency = '" + collection_frequency + "'" +
        ",data_type = '" + data_type + "'" +
        ",remarks = '" + remarks + "'" +
        ",collection_method = '" + collection_method + "'" +
        ",collection_time = '" + collection_time + "'" +
        ",source = '" + source + "'" +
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
        DataCollectionEntity datacollectionEntity = (DataCollectionEntity) o;
        if(datacollectionEntity != null){
            return id.equals(datacollectionEntity.id);
        }else{
            return true;
        }
    }
}