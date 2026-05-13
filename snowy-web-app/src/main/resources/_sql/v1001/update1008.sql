DROP TABLE IF EXISTS `biz_draft`;
CREATE TABLE `biz_draft`  (
                                      `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                      `TARGET_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标记',
                                      `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
                                      `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                      `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                      `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                      `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                      `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                      `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '草稿数据',
                                      `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                      PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '草稿表' ROW_FORMAT = DYNAMIC;

INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1843566691424456706', '1814109706274746370', '待发货项目', 'waitShipment', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/saleproject/waitShipment', 'biz/saleproject/waitShipment', NULL, NULL, 'TRUE', 1, NULL, 'NOT_DELETE', '2024-10-08 16:18:46', '1543837863788879870', '2024-10-09 15:30:05', '1543837863788879870');
ALTER TABLE biz_sale_project ADD COLUMN LOGISTICS_CATEGORY VARCHAR(50) DEFAULT '' COMMENT '物流类型';

INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1844929564625129473', '1814109706274746370', '已发货项目', 'completeProjectList', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/saleproject/completeProjectList', 'biz/saleproject/completeProjectList', NULL, NULL, 'TRUE', 1, NULL, 'NOT_DELETE', '2024-10-12 10:34:20', '1543837863788879870', '2024-10-12 10:34:29', '1543837863788879870');
ALTER TABLE biz_sale_project_invoicing ADD COLUMN UNIT_PHONE VARCHAR(50) DEFAULT '' COMMENT '单位电话';
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1844997856870068225', '1816785552869478402', '销售项目标底类型', 'specimenCategory', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-12 15:05:42', '1543837863788879870', '2024-10-12 15:21:22', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1845001830507540482', '1844997856870068225', '抢标', 'GrabTheBid', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-12 15:21:30', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1845001951504822273', '1844997856870068225', '自己品牌', 'OwnBrand', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-12 15:21:58', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');

ALTER TABLE biz_sale_project ADD COLUMN SPECIMEN_CATEGORY VARCHAR(50) DEFAULT '' COMMENT '标底类型';
ALTER TABLE biz_sale_project ADD COLUMN SPECIMEN_NAME VARCHAR(50) DEFAULT '' COMMENT '品牌名称';

DROP TABLE IF EXISTS `sale_project_product_item_relation`;
CREATE TABLE `sale_project_product_item_relation`  (
                                                       `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                                       `OBJECT_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发货产品ID',
                                                       `TARGET_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产品id',
                                                       `MARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '标记',
                                                       `NUMBER` decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '数量',
                                                       `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                                       `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                                       `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                                       `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                                       `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                                       `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
                                                       `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                                       `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
                                                        PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '发货产品关系用于保存套件产品关系' ROW_FORMAT = DYNAMIC;



ALTER TABLE biz_sale_project_product_item ADD COLUMN MARK VARCHAR(50) DEFAULT '' COMMENT '标记';



ALTER TABLE settlement_account ADD COLUMN org varchar(20) DEFAULT '' COMMENT '所属部门';
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1840320538423676930', '0', '数据报表', NULL, NULL, 'MENU', '1548901111999773976', 'CATALOG', '/7246086226690707456', NULL, 'calculator-outlined', NULL, 'TRUE', 6, NULL, 'NOT_DELETE', '2024-09-29 17:19:43', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1840324977356263425', '1840320538423676930', '基本数据', 'bizDataReport', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/bizdatareport/index', 'biz/bizdatareport/index', NULL, NULL, 'TRUE', 1, NULL, 'NOT_DELETE', '2024-09-29 17:37:21', '1543837863788879870', '2024-09-29 17:51:24', '1543837863788879870');



ALTER TABLE supplier ADD COLUMN ALIAS_NAME varchar(20) DEFAULT '' COMMENT '账号别名';


INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1846788826271870977', '1823266037671813122', '付款申请', 'Process_make_payment', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-17 13:42:23', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1846789366733107202', '1820274778361561090', '付款申请管理员审批', NULL, 'Process_make_payment-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', '2024-10-17 13:44:31', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1846789576251174913', '1820274778361561090', '付款申请财务审批', NULL, 'Process_make_payment-Activity_pay_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', '2024-10-17 13:45:21', '1543837863788879870', NULL, NULL);
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1846793018902351874', '1823988104788615170', '支出财务审批', 'Activity_pay_approval', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-17 13:59:02', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');

ALTER TABLE biz_sale_project ADD COLUMN DELIVERY_NOTE varchar(50) DEFAULT '' COMMENT '发货备注';
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1847199911189676034', '1833745204712558593', '已取消', 'Canceled', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-18 16:55:53', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1847205104321105922', '1833782955767947266', 'red', 'Canceled', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-18 17:16:31', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1847153052312219649', '1840320538423676930', '结算账户统计', 'bizDataReportSettlement', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/bizdatareport/settlement', 'biz/bizdatareport/settlement', NULL, NULL, 'TRUE', 99, NULL, 'NOT_DELETE', '2024-10-18 13:49:41', '1543837863788879870', '2024-10-18 13:50:17', '1543837863788879870');



DROP TABLE IF EXISTS `sys_user_process_config`;
CREATE TABLE `sys_user_process_config`  (
                               `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                               `CONFIG_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '配置json',
                               `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                               `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                               `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                               `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                               `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                               `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                               `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
                               PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户流程系统配置表' ROW_FORMAT = DYNAMIC;


INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1850801641324355586', '1834061300552368129', '往来', 'dealings', 'FRM', 20, NULL, 'NOT_DELETE', '2024-10-28 15:27:52', '1543837863788879870', '2024-10-28 15:29:20', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1850801708416442370', '1834061145421840385', '往来', 'dealings', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-28 15:28:08', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1850801883507662849', '1834061145421840385', '其他收入', 'other', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-28 15:28:50', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1850802104992079874', '1834061300552368129', '固定资产', 'fixedAssets', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-28 15:29:43', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');




DROP TABLE IF EXISTS `biz_collection_receipt`;
CREATE TABLE `biz_collection_receipt`  (
                                            `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                            `PAYMENT_RECORD_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收入单编号',
                                            `REMARK` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注',
                                            `PLAY_STATUS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结算状态',
                                            `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '代收款金额',
                                            `SETTLEMENT_AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '已结算',
                                            `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                            `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                            `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                            `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                            `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                            `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                            `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
                                            PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '代收款记录表' ROW_FORMAT = DYNAMIC;

INSERT INTO `SYS_RESOURCE` VALUES ('1851139497817325570', '1838847142426841090', '代收款单管理', 'bizcollectionreceipt', 'JBPNEeKYeX', 'MENU', '1548901111999773976', 'MENU', '/biz/bizcollectionreceipt', 'biz/bizcollectionreceipt/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1851139497817325571', '1851139497817325570', '新增代收款单', NULL, 'bizCollectionReceiptAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1851139497817325574', '1851139497817325570', '批量删除代收款单', NULL, 'bizCollectionReceiptBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1851139497817325572', '1851139497817325570', '编辑代收款单', NULL, 'bizCollectionReceiptEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1851139497817325573', '1851139497817325570', '删除代收款单', NULL, 'bizCollectionReceiptDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);



ALTER TABLE biz_expenditure_record ALTER COLUMN OBJECT_ID SET DEFAULT '';
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851138251194679297', '1826583223589089282', '结算状态', 'Settlement_Status', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-29 13:45:26', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851138705949507586', '1851138251194679297', '已结算', 'AlreadySettled', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-29 13:47:15', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851138854792773633', '1851138251194679297', '未结算', 'Unsettled', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-29 13:47:50', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851140911239053313', '1834061145421840385', '代收款', 'Collection', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-29 13:56:00', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851151982150586370', '1834061300552368129', '代收款还款', 'repayment', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-29 14:40:00', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');


DROP TABLE IF EXISTS `biz_debit_note`;
CREATE TABLE `biz_debit_note`  (
                                   `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                   `EXPENDITURE_RECORD_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支出单编号',
                                   `REMARK` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注',
                                   `PLAY_STATUS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结算状态',
                                   `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '借款金额金额',
                                   `SETTLEMENT_AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '已还款金额',
                                   `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                   `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                   `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                   `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                   `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                   `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                   `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
                                   PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '借款代付记录表' ROW_FORMAT = DYNAMIC;



/*
 Source Server Type: MySQL
 Date:  2024/10/29 16:29
*/

INSERT INTO `SYS_RESOURCE` VALUES ('1851179583665692674', '1838847142426841090', '借款/代付单管理', 'bizdebitnote', 'ihFgJRjIYx', 'MENU', '1548901111999773976', 'MENU', '/biz/bizdebitnote', 'biz/bizdebitnote/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1851179583665692675', '1851179583665692674', '新增借款/代付单', NULL, 'bizDebitNoteAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1851179583665692678', '1851179583665692674', '批量删除借款/代付单', NULL, 'bizDebitNoteBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1851179583665692676', '1851179583665692674', '编辑借款/代付单', NULL, 'bizDebitNoteEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

INSERT INTO `SYS_RESOURCE` VALUES ('1851179583665692677', '1851179583665692674', '删除借款/代付单', NULL, 'bizDebitNoteDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);


INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851176964188626946', '1834061300552368129', '借款/代付款', 'loan', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-29 16:19:16', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851189043473764353', '1834061145421840385', '(借款/代付)还款', 'LoanRepayment', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-29 17:07:16', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');

ALTER TABLE sys_user ADD COLUMN BASIC_SALARY decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '基本工资';
DROP TABLE IF EXISTS `biz_user_vacation`;
CREATE TABLE `biz_user_vacation`  (
                                      `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                      `USER_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户编号',
                                      `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '天数',
                                      `USED_AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '剩余天数',
                                      `CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '假期类型',
                                      `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                      `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                      `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                      `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                      `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                      `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                      `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
                                      PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户剩余假期记录表' ROW_FORMAT = DYNAMIC;



DROP TABLE IF EXISTS `leave_application`;

DROP TABLE IF EXISTS `biz_leave_application`;
CREATE TABLE biz_leave_application (
                                       `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                       USER_ID  varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '请假userId',
                                       `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程iD',
                                       category VARCHAR(50) NOT NULL COMMENT '请假类型（如年假、病假、事假等）',

                                       AMOUNT decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '天数',
                                       REMARK TEXT COMMENT '请假原因',
                                       START_TIME datetime NOT NULL COMMENT '请假开始日期',
                                       END_TIME datetime NOT NULL COMMENT '请假结束日期',
                                       `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                       `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                       `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                       `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                       `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                       `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id'

) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '请假出差单' ROW_FORMAT = DYNAMIC;
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851509177828519938', '0', '用户假期分类', 'vacation', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-30 14:19:22', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851510657235038209', '1851509177828519938', '年假', 'annualLeave', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-30 14:25:15', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851785482264387586', '1823266037671813122', '请假出差申请', 'Process_ask_leave', 'FRM', 99, NULL, 'NOT_DELETE', '2024-10-31 08:37:18', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1851877978822758402', '1851509177828519938', '出差', 'out', 'FRM', 1, NULL, 'NOT_DELETE', '2024-10-31 14:44:51', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1851785740063088641', '1820274778361561090', '请假申请同意审批', NULL, 'Process_ask_leave-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', '2024-10-31 08:38:20', '1543837863788879870', NULL, NULL);



ALTER TABLE biz_product ADD COLUMN `ORG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属组织';



INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1852154332889829377', '1851509177828519938', '事假', 'leaveOfAbsence', 'FRM', 1, NULL, 'NOT_DELETE', '2024-11-01 09:02:59', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1852154477043863554', '1851509177828519938', '生日假期', 'BirthdayLeave', 'FRM', 99, NULL, 'NOT_DELETE', '2024-11-01 09:03:33', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');

INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1852243131535753217', '1810553106630684674', '销售额统计', 'report', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/saleproject/report', 'biz/saleproject/report', NULL, NULL, 'TRUE', 99, NULL, 'NOT_DELETE', '2024-11-01 14:55:50', '1543837863788879870', NULL, NULL);


