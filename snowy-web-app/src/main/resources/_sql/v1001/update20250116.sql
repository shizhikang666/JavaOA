INSERT INTO `SYS_RESOURCE` VALUES ('1879699168964333570', '1838847142426841090', '请假记录表管理', 'bizleaveapplication', 'CEipyr0sU9', 'MENU', '1548901111999773976', 'MENU', '/biz/bizleaveapplication', 'biz/bizleaveapplication/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1879699168964333571', '1879699168964333570', '新增请假记录表', NULL, 'bizLeaveApplicationAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1879699168964333574', '1879699168964333570', '批量删除请假记录表', NULL, 'bizLeaveApplicationBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1879699168964333572', '1879699168964333570', '编辑请假记录表', NULL, 'bizLeaveApplicationEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1879699168964333573', '1879699168964333570', '删除请假记录表', NULL, 'bizLeaveApplicationDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
ALTER TABLE biz_product  ADD COLUMN COVER_IMAGE VARCHAR(255),ADD COLUMN RECONCILIATION_TYPE VARCHAR(20),ADD COLUMN RECONCILIATION_AMOUNT DECIMAL(10, 2);
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1879801182440316929', '1814635949915140097', '修改对账金额', NULL, 'editReconciliation', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 5, NULL, 'NOT_DELETE', '2025-01-16 16:01:42', '1543837863788879870', '2025-01-16 16:01:49', '1543837863788879870');
ALTER TABLE customer ADD COLUMN FIRST_CONTACT_TIME DATETIME DEFAULT CURRENT_TIMESTAMP;


DROP TABLE  BIZ_SALE_PROJECT_PRODUCT_INFO;
CREATE TABLE BIZ_SALE_PROJECT_PRODUCT_INFO (
                                               `ID` VARCHAR(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                               `PRODUCT_ID` VARCHAR(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品id',
                                               `TARGET_ID` VARCHAR(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '目标产品',
                                               `CONTENT_TEXT` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
                                               `REMARK` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
                                               `ALIAS` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '别名',
                                               `VERSION_TYPE` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '版本类型',
                                               `VERSION_REMARK` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '版本备注',
                                               `ABBREVIATION` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '简称',
                                               `HARDWARE` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '配置硬件',
                                               `OLD_CODE` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '原序列码',
                                               `DELETE_FLAG` VARCHAR(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                               `EXT_JSON` LONGTEXT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扩展内容',
                                               `CREATE_TIME` DATETIME NULL DEFAULT NULL COMMENT '创建时间',
                                               `CREATE_USER` VARCHAR(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                               `UPDATE_TIME` DATETIME NULL DEFAULT NULL COMMENT '修改时间',
                                               `UPDATE_USER` VARCHAR(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                               `TENANT_ID` VARCHAR(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                               PRIMARY KEY (`ID`)
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售产品信息表' ROW_FORMAT = DYNAMIC;

INSERT INTO `SYS_RESOURCE` VALUES ('1881900288746885121', '1814109706274746370', '软件打包表管理', 'saleprojectproductinfo', 'asjrDtD5EB', 'MENU', '1548901111999773976', 'MENU', '/biz/saleprojectproductinfo', 'biz/saleprojectproductinfo/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1881900288746885122', '1881900288746885121', '新增软件打包表', NULL, 'bizSaleProjectProductInfoAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1881900288746885125', '1881900288746885121', '批量删除软件打包表', NULL, 'bizSaleProjectProductInfoBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1881900288746885123', '1881900288746885121', '编辑软件打包表', NULL, 'bizSaleProjectProductInfoEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1881900288746885124', '1881900288746885121', '删除软件打包表', NULL, 'bizSaleProjectProductInfoDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

ALTER TABLE biz_payroll ADD COLUMN  `YEAR_END_BONUS` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '年终奖';

ALTER TABLE biz_payroll ADD COLUMN  `POST_WAGE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '岗位工资';

ALTER TABLE biz_payroll ADD COLUMN  `PRIVATE_ACCOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '现金私账';
ALTER TABLE biz_payroll ADD COLUMN  `PUBLIC_ACCOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '公账';
ALTER TABLE biz_payroll ADD COLUMN  `REMARK` LONGTEXT  COMMENT '备注';



/**
  团队
 */
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1880523319602049025', '1819649482604236801', '待办事项管理', 'bizteamproject', 'gcEwLlLt86', 'MENU', '1548901111999773976', 'MENU', '/biz/bizteamproject', 'biz/bizteamproject/index', NULL, NULL, 'TRUE', 99, NULL, 'NOT_DELETE', NULL, NULL, '2025-01-20 14:01:59', '1543837863788879870');


CREATE TABLE biz_team_project (
                             `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                             `NAME` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL  COMMENT '项目名称',
                             `DESCRIPTION` TEXT COMMENT '项目描述',
                             `PROJECT_STATUS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目状态',
                             `COMPLETION_TIME` datetime NULL DEFAULT NULL COMMENT '完成结束时间',
                             `USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属用户',
                             `ORG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属部门',
                             `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
                             `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                             `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                             `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                             `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                             `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                             `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id'

) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '团队项目表' ROW_FORMAT = DYNAMIC;


/**
  项目成员表
 */
CREATE TABLE biz_team_project_user (
                                  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                  `TEAM_PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL  COMMENT '团队编号',
                                  `USER_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属用户',
                                  `ROLE_TYPE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户角色标识',
                                  `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id'

) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '事项成员表' ROW_FORMAT = DYNAMIC;


CREATE TABLE biz_team_project_comment (
                                          `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                          `TEAM_PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL  COMMENT '团队编号',
                                          `STATUS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '事项状态，中文存储',
                                          `STATUS_COLOR` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '事项状态颜色',
                                          `CONTENT_TEXT` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
                                          `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                          `EXT_JSON`  longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扩展内容',
                                          `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                          `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                          `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                          `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                          `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '事项时间轴' ROW_FORMAT = DYNAMIC;


CREATE TABLE biz_team_project_comment_reply (
                                                `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                                `TARGET_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT 'comment',
                                                `CONTENT_TEXT` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
                                                `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                                `EXT_JSON`  longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扩展内容',
                                                `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                                `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                                `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                                `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                                `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id'

) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '时间轴回复表' ROW_FORMAT = DYNAMIC;






CREATE TABLE biz_team_project_task_category (
                                       `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                       `TEAM_PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL  COMMENT '团队编号',
                                       `TITLE` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类标题',
                                       `EXT_JSON`  longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扩展内容',
                                       `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
                                       `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                       `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                       `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                       `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                       `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                       `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '事项任务表' ROW_FORMAT = DYNAMIC;



CREATE TABLE biz_team_project_task (
                                          `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                          `TEAM_PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL  COMMENT '团队编号',
                                          `TEAM_PROJECT_TASK_CATEGORY_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL  COMMENT '分类id',
                                          `STATUS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '事项状态',
                                          `TITLE` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务标题',
                                          `PROGRESS` int(10)  DEFAULT 0 COMMENT '任务进度',
                                          `CONTENT_TEXT` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务目标',
                                          `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                          `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
                                          `EXT_JSON`  longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扩展内容',
                                          `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                          `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                          `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                          `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                          `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                          `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '事项任务表' ROW_FORMAT = DYNAMIC;



CREATE TABLE biz_team_project_task_user(
                                           `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                           `USER_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL  COMMENT '用户编号',
                                           `TEAM_PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL  COMMENT '团队编号',
                                           `TEAM_PROJECT_TASK_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '事项ID',
                                           `ROLE_TYPE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户角色标识',
                                           `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                           `EXT_JSON`  longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扩展内容',
                                           `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                           `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                           `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                           `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                           `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '事项任务用户表' ROW_FORMAT = DYNAMIC;




CREATE TABLE biz_team_project_task_comment (
                                       `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                       `TEAM_PROJECT_TASK_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '事项ID',
                                       `TEAM_PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL  COMMENT '团队编号',
                                       `CONTENT_TEXT` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
                                        `CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类型 log or comment',
                                       `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                       `EXT_JSON`  longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扩展内容',
                                       `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                       `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                       `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                       `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                       `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id'
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '事项日志评论表' ROW_FORMAT = DYNAMIC;


-- ----------------------------
-- Table structure for sys_relation
-- ----------------------------
DROP TABLE IF EXISTS `biz_relation`;
CREATE TABLE `biz_relation`  (
                                 `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                 `OBJECT_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象ID',
                                 `TARGET_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '目标ID',
                                 `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
                                 `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
                                 `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                 PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '关系' ROW_FORMAT = DYNAMIC;







CREATE TABLE `dev_subscription`  (
                                 `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                 `END_POINT` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象ID',
                                 `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                 `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                 `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
                                 `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                 PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'webpush订阅信息表' ROW_FORMAT = DYNAMIC;



ALTER TABLE biz_sale_project ADD COLUMN  `REPEAL_CONTENT` LONGTEXT  COMMENT '作废原因';
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1881184539363418113', '1819649482604236801', '待办详情', 'bizteamprojectdetails', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/bizteamprojectdetails', 'biz/bizteamproject/details/index', NULL, NULL, 'FALSE', 99, NULL, 'NOT_DELETE', '2025-01-20 11:38:40', '1543837863788879870', '2025-01-20 15:44:40', '1543837863788879870');
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1920008237105627137', '1810553106630684674', '作废项目', 'cancelProject', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/saleproject/cancelProjectList', 'biz/saleproject/cancelProject', NULL, NULL, 'TRUE', 99, NULL, 'NOT_DELETE', '2025-05-07 14:50:10', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1930887008028639233', '1810553106630684674', '项目案例', 'dealProjectCaseList', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/saleproject/dealProjectCaseList', 'biz/saleproject/dealProjectCaseList', NULL, NULL, 'TRUE', 3, NULL, 'NOT_DELETE', '2025-06-06 15:18:32', '1543837863788879870', '2025-06-06 15:18:41', '1543837863788879870');
