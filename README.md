# Java 基础练习

Java 课程学习过程中的练习代码，按练习目录归档（JDK 8+）。

## 目录一览

| 路径 | 主题 |
|---|---|
| `FileCreateDemo.java` | File 类基础：创建 `myFolder/subFolder` 目录 |
| `FileLabProject/src/IoLabTask.java`、`io_lab/` | 文件 IO 实验：目录创建与文件读写（数据文件在 `io_lab/`） |
| `java26061/`、`java26065/` | 文件复制 / 读写练习（`file.txt` → `output.txt`） |
| `java26608/` | 把字符串数组写入 `students.txt` 的 IO 练习 |
| `java26508/PetManagement.java` | 抽象类 `Pet` + 继承：宠物管理 |
| `homeworkjava/StudentManagementSystem.java` | 学生成绩管理（语文 / 数学 / 英语） |
| `java26424/Test.java` | 抽象类 `Person` / `Student` 综合练习 |
| `java26420/J26420.java` | 继承与构造方法练习（角色类） |
| `java26330/J26330.java`、`java26417/J26417.java` | 栈算法：删除字符串中相邻重复项 |
| `java26327/Person.java` | 类与对象：字段、构造方法、方法 |
| `jk501/Car.java`、`java26518/J26518.java` | `Car` 类（成员变量 gas、构造方法） |
| `Interfaccelab/Interfacelab/` | **接口实验**：`com.lab.shape` 图形接口 / `com.lab.phone` 手机接口 / `com.lab.conflict` 接口冲突，共 12 个类 |
| `java260652/`、`java26320/`、`java26323/`、`java26403/`、`java26413/`、`java26525/`、`javaa26529/`、`javaexercise/`、`jdi26320/` | 课堂小练习（Hello World、变量、类与对象等；个别是未完成的占位文件） |

## 编译运行

```bash
# 单文件练习（示例）
javac javaa26529/J26529.java
java -cp javaa26529 J26529
```

- 含文件 IO 的练习（如 `java26061/J26061.java`、`java26608/J26608.java`）请在仓库根目录下运行
- `Interfaccelab/Interfacelab/src` 是标准包结构，可用 IDE 打开 `Interfacelab` 目录运行 `ShapeTest` / `PhoneTest` / `ConflictTest`
