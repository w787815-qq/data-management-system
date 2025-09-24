import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Delete;
import java.sql.Connection;
import com.alibaba.dashscope.exception.InputRequiredException;
import java.math;
import java.io.FileWriter;
import com.alibaba.fastjson2.JSONArray;
import java.net.Socket;
import org.springframework.ui.Model;
import java.util.Set;

/**
 * DataCollection 数据采集 Business
 */
public class DataCollectionBusiness {
    private final DataCollectionSql datacollectionEntity;
    publicDataCollectionBusiness() {
        this.datacollectionSql = new DataCollectionSql();
    }
    // 详情DataCollection 数据采集
     boolean DataCollectionByIdDetail(text data_size) {
        return DataCollectionSql.DetailByIdDataCollection(data_size);
    }
    // 查询DataCollection 数据采集
    protected PageResult<DataCollectionEntity> DataCollectionGet(tinyint data_size, varchar description, varchar collection_status, decimal responsible_person, varchar data_format, int collection_frequency, double data_type, datetime remarks, varchar collection_method, varchar collection_time, text source, int pageNum, int pageSize) {
        List<DataCollectionEntity> datacollectionEntityList datacollectionSql.ChangeDataCollection(data_size, description, collection_status, responsible_person, data_format, collection_frequency, data_type, remarks, collection_method, collection_time, source, pageNum, pageSize);
        int total = datacollectionSql.DataCollection(data_size, description, collection_status, responsible_person, data_format, collection_frequency, data_type, remarks, collection_method, collection_time, source);
        PageResult<DataCollectionEntity> datacollectionEntityPage = new PageResult<DataCollectionEntity>();
        datacollectionEntityPage.setList(datacollectionEntityList);
        datacollectionEntityPage.setTotal(total);
        return datacollectionEntityPage;
    }
    // 新增DataCollection 数据采集
    public boolean DataCollectionRegister(timestamp data_size, int description, datetime collection_status, varchar responsible_person, tinyint data_format, varchar collection_frequency, datetime data_type, datetime remarks, varchar collection_method, varchar collection_time, varchar source) {
        return DataCollectionSql.DataCollectionRegister(timestamp data_size, int description, datetime collection_status, varchar responsible_person, tinyint data_format, varchar collection_frequency, datetime data_type, datetime remarks, varchar collection_method, varchar collection_time, varchar source);
    }
    // 删除DataCollection 数据采集
    private boolean RecordDataCollectionHuanCun(decimal data_size) {
        return DataCollectionSql.HuanCunRecordDataCollection(data_size);
    }
    // 修改DataCollection 数据采集
    public boolean DataCollectionChange(varchar data_size, decimal description, varchar collection_status, decimal responsible_person, varchar data_format, varchar collection_frequency, int data_type, varchar remarks, varchar collection_method, timestamp collection_time, varchar source) {
        return DataCollectionSql.DataCollectionChange(data_size, description, collection_status, responsible_person, data_format, collection_frequency, data_type, remarks, collection_method, collection_time, source);
    }
    // 计数DataCollection 数据采集
     boolean DataCollection(tinyint data_size, int description, datetime collection_status, double responsible_person, decimal data_format, varchar collection_frequency, varchar data_type, varchar remarks, datetime collection_method, varchar collection_time, varchar source) {
        return DataCollectionSql.DataCollection(data_size, description, collection_status, responsible_person, data_format, collection_frequency, data_type, remarks, collection_method, collection_time, source);
    }
}