# 详细设计

## 模块划分

```mermaid
classDiagram
	七岁以下儿童生长发育评价与分析 --> 数据分析模块
	七岁以下儿童生长发育评价与分析 --> 评估结果导出模块
	七岁以下儿童生长发育评价与分析 --> 认证模块
	七岁以下儿童生长发育评价与分析 --> 数据修改模块
	七岁以下儿童生长发育评价与分析 --> 数据存储模块
	数据分析模块 --> 数据分析服务	
	数据分析模块 --> 数据统计服务
	数据分析服务 --> 数据分析算法模块
	数据分析服务 --> 分类算法模块
	数据统计服务 --> 分类算法模块
	数据统计服务 --> 文件写入模块
	评估结果导出模块 --> 评估模块
	评估结果导出模块 --> 数据读入模块
	评估模块 --> 评估算法模块
	评估模块 --> 评估表导入模块
```

## 数据分析模块

```mermaid
classDiagram
StatisticsService --> ClassificationRule
	StatisticsService --> ExcelWritter
    ExcelWritter --> SheetWriter
    class StatisticsService {
    	<<interface>>
    	+getStatisticFile(year, data)
    	+getPatientBill(year, data)
    }
    class ClassificationRule {
    	<<interface>>
    	+judge(datum)
    }
    class ExcelWritter {
    	+convertToWorkBook()
    	+register(sheetName, sheetWriter, data)
    }
    class SheetWriter {
    	<<interface>>
    	+write(statistics, sheet)
    }
```

<table>
    <tr>
    	<th></th>
        <th>输入</th>
        <th>输出</th>
    </tr>
    <tr>
    	<td rowspan=4>数据统计模块</td>
        <td>年份</td>
        <td rowspan=2>患病花名</td>
    </tr>
    <tr>
        <td>用户id</td>
    </tr>
    <tr>
		<td>年份</td>
        <td rowspan=2>统计结果</td>
    </tr>
    <tr>
        <td>用户id</td>
    </tr>
    <tr>
    	<td>数据分析模块</td>
        <td></td>
        <td></td>
    </tr>
</table>
## 评估结果导出模块

```mermaid
classDiagram
	StandardDataDB <|.. SerializationFileReader
	StandardDataDB <|.. StandardDataExcelReader
	AssessFileService --> AssessSerivce
	AssessFileService --> Excelhander
	AssessSerivce --> AssessMath
	AssessSerivce --> StandardDataDB
	class AssessFileService{
		+assessFile(file, userId)
	}
	class AssessSerivce{
		+assessChildren(childInfoList, userId)
	}
	class AssessMath{
		+bmiAssess(bmi, standardData)
		+eyeSightAssess(eyeSight, standardData)
		+dioptricAssess(dioptric, standardData)
		+hbAssess(hb, standardData)
	}
	class StandardDataDB{
		<<interface>>
		+register(key, sheetName, fileReader)
		+get(key)
	}
	class Excelhander{
		-requireLegality(file)
		+getChildrenInfo(file)
	}
	
	IllegalExcelFormatException <|-- KnownException
	IllegalExcelFormatException <|-- UnknownException
	KnownException <|-- IdentityDoNotMatchGenderException
	KnownException <|-- WrongCellFormatException
```

<table>
    <tr>
    	<th></th>
        <th>输入</th>
        <th>输出</th>
    </tr>
    <tr>
    	<td>评估结果导出模块</td>
        <td>体检登记表</td>
        <td>体检登记表（评估后）</td>
    </tr>
    <tr>
        <td>评估模块</td>
        <td>儿童体检信息</td>
        <td>儿童评估结果</td>
    </tr>
    <tr>
    	<td>评估算法模块</td>
        <td>标准数据，<br/>儿童体检数据</td>
        <td>儿童评估结果</td>
    </tr>
    <tr>
        <td>评估表读入模块</td>
        <td>评估标准文件</td>
        <td>标准数据</td>
    </tr>
    <tr>
        <td rowspan=3>数据读入模块</td>
        <td>体检登记表</td>
        <td>是否验证成功</td>
    </tr>
    <tr>
        <td>体检登记表</td>
		<td>儿童体检信息</td>
    </tr>
    <tr>
        <td>体检登记表</td>
        <td>体检登记表（评估后）</td>
    </tr>
</table>

## 数据存储模块

```mermaid
classDiagram
	ChildDBService --> ChildMapper
	ChildDBService --> ChildInfoMapper
	ChildDBService --> ClassMapper
	ChildDBService --> SchoolMapper
	UserDBSerivce --> UserMapper
	UploadDataStatusDBService --> UploadDataStatusMapper
	<<interface>> UserMapper
	<<interface>> ChildMapper
	<<interface>> ChildInfoMapper
	<<interface>> ClassMapper
	<<interface>> SchoolMapper
	<<interface>> UploadDataStatusDBService
	<<interface>> UploadDataStatusMapper
	class UserDBSerivce {
		+getUser(name,password)
	}
	class ChildDBService {
    	<<interface>>
    	+getAllDataOfChildrenById(idList, userId)
    	+getAllDataOfChildrenByName(nameList, userId)
		+getAllDataOfChildrenByYear(year, userId)
		+updateChild(child)
		+insertChildren(childrenList, userId)
	}
	class UploadDataStatusDBService{
		+updateStatus(upLoadStatusList, userId)
		+insertStatus(upLoadStatusList, userId)
		+getUnuploadData(userId)
	}
```

<table>
    <tr>
        <th></th>
    	<th>输入</th>
        <th>输出</th>
    </tr>
    <tr>
    	<th rowspan=5>儿童数据存储模块</th>
        <td>身份证列表</td>
        <td>儿童信息及所有体检信息</td>
    </tr>
    <tr>
        <td>名字列表</td>
        <td>儿童信息及所有体检信息</td>
    </tr>
    <tr>
        <td>年份</td>
        <td>当年所有儿童的信息及体检信息</td>
    </tr>
    <tr>
        <td>儿童信息</td>
        <td>void</td>
    </tr>
     <tr>
        <td>儿童信息列表</td>
        <td>void</td>
    </tr>
    <tr>
        <th>用户数据存取模块</th>
        <td>身份证列表</td>
        <td>儿童信息及所有体检信息</td>
    </tr>
</table>





