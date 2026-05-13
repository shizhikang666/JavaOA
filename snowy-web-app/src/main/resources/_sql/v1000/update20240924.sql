DROP TABLE IF EXISTS `customer`;
CREATE TABLE `customer`  (
                             `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                             `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户名称',
                             `CONTACTS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人',
                             `PHONE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
                             `DETAILS_ADDRESS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '详细地址',
                             `ADDRESS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户地区',
                             `SOURCE_TYPE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户来源',
                             `CUSTOM_TYPE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户类型',
                             `ORG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属组织组织',
                             `USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属用户',
                             `STATUS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '状态',
                             `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序编码',
                             `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                             `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                             `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                             `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                             `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                             `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
                             `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                             `FILE_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '营业执照',
                             PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '客户表' ROW_FORMAT = DYNAMIC;


DROP TABLE IF EXISTS `BIZ_SALE_PROJECT_INVOICING`;
-- 开票信息
CREATE TABLE `BIZ_SALE_PROJECT_INVOICING`  (
                                               `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                               `PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目编号',
                                               `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '开票金额',
                                               `INVOICING_STATE` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票状态',
                                               `INVOICING_CATEGORY` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票类型',
                                               `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '流程编号',
                                               `REMARK` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
                                               `COMPANY_NAME` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开票公司',
                                               `CUSTOMER_COMPANY` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '客户公司',
                                               `UNIT` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '单位全称',
                                               `PHONE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
                                               `TAXPAYER` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '纳税人号',
                                               `CORPORATE_ACCOUNT` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对公账户',
                                               `BANK_NAME` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户银行',
                                               `UNIT_ADDRESS` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '单位地址',
                                               `HARVEST_ADDRESS` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发票地址',
                                               `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                               `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                               `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                               `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                               `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                               `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
                                               `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                               PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '开票信息表' ROW_FORMAT = DYNAMIC;


INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838140276977745922', '1816785552869478402', '销售项目付款方式', 'payerCategory', 'FRM', 0, NULL, 'NOT_DELETE', '2024-09-23 16:56:08', '1543837863788879870', '2024-09-23 17:04:05', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838141277226975233', '1838140276977745922', '款到发货', 'DeliveryUponPayment', 'FRM', 99, NULL, 'NOT_DELETE', '2024-09-23 17:00:06', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838141446177734658', '1838140276977745922', '货到付款', 'CashOnDelivery', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-23 17:00:46', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838141975133995009', '1838140276977745922', '分期付款', 'hirePurchase', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-23 17:02:53', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838765688611168257', '0', '开票信息分类', 'InvoicingCategory', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 10:21:17', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838766230716571649', '1838765688611168257', '专票', 'SpecialTicket', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 10:23:27', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838766329714728962', '1838765688611168257', '普票', 'GeneralTicket', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 10:23:50', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1838847142426841090', '0', '财务', NULL, NULL, 'MENU', '1548901111999773976', 'CATALOG', '/7244612831595728896', NULL, 'pay-circle-outlined', NULL, 'TRUE', 6, NULL, 'NOT_DELETE', '2024-09-25 15:44:58', '1543837863788879870', NULL, NULL);
UPDATE `sys_resource` SET `PARENT_ID` = '1838847142426841090', `TITLE` = '结算账户表管理', `NAME` = 'settlementaccount', `CODE` = 'J4sOyVfpB3', `CATEGORY` = 'MENU', `MODULE` = '1548901111999773976', `MENU_TYPE` = 'MENU', `PATH` = '/biz/settlementaccount', `COMPONENT` = 'biz/settlementaccount/index', `ICON` = NULL, `COLOR` = NULL, `VISIBLE` = 'TRUE', `SORT_CODE` = 99, `EXT_JSON` = NULL, `DELETE_FLAG` = 'NOT_DELETE', `CREATE_TIME` = NULL, `CREATE_USER` = NULL, `UPDATE_TIME` = '2024-09-25 15:45:16', `UPDATE_USER` = '1543837863788879870' WHERE `ID` = '1810844576688263169';
DROP TABLE IF EXISTS `biz_sale_project`;
CREATE TABLE `biz_sale_project`  (
                                     `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                     `CUSTOMER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目所属客户编号',
                                     `PROJECT_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目名称',
                                     `PROJECT_STATE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目状态',
                                     `PLAY_STATE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '付款状态',
                                     `VISIBILITY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目显示状态',
                                     `INIT_PRICE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '订单初始金额',
                                     `TOTAL_PRICE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '累计金额',
                                     `AMOUNT_COLLECTED` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '累计收款金额',
                                     `PROJECT_CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '类别直采||默认',
                                     `USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目负责人',
                                     `ORG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目所属组织',
                                     `REMARK` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '备注',
                                     `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                     `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                     `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                     `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                     `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                     `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                     `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
                                     `CONSIGNEE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '收货人',
                                     `PHONE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '联系电话',
                                     `UNIT` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '收获单位',
                                     `ADDRESS` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '收获地址',
                                     `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '流程编号',
                                     `ACCOUNT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结算账户',
                                     `PAYER_CATEGORY` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结算方式',
                                     `FREIGHT_CATEGORY` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '运费付款方式',
                                     `FREIGHT` decimal(15, 2) NULL DEFAULT 0.00 COMMENT '运费',
                                     `AREA` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目所属地区',
                                     `DETAILS_ADDRESS` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目详细地址',
                                     `PROJECT_CODE` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '项目编号',
                                     `COMPLETION_DATE` datetime NULL DEFAULT NULL COMMENT '成交日期',
                                     `REBATE_AMOUNT` decimal(15, 2) NULL DEFAULT NULL COMMENT '回扣金额',
                                     PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售项目表' ROW_FORMAT = DYNAMIC;
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838871832700682242', '0', '开票信息状态', 'INVOICING_STATE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 17:23:04', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838872028310437889', '1838871832700682242', '已开', 'INVOICING_STATE_COMPLETE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 17:23:51', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1838872189031972865', '1838871832700682242', '待开', 'INVOICING_STATE_WAIT', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 17:24:29', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `SYS_RESOURCE` VALUES ('1838874752892567553', '1838847142426841090', '开票信息表管理', 'saleprojectinvoicing', 'Txc7DtafwT', 'MENU', '1548901111999773976', 'MENU', '/biz/saleprojectinvoicing', 'biz/saleprojectinvoicing/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `SYS_RESOURCE` VALUES ('1838874752892567555', '1838874752892567553', '编辑开票信息表', NULL, 'bizSaleProjectInvoicingEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

-- 添加乐观锁标记
ALTER TABLE customer ADD COLUMN VERSION INT(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记';
ALTER TABLE customer ADD COLUMN DEAL_AMOUNT decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '成交次数';
ALTER TABLE biz_sale_project ADD COLUMN DEAL_AMOUNT decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '成交次数';


INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1839191066567897089', '1834061145421840385', '利息收入', 'INTEREST_INCOME', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-26 14:31:35', '1543837863788879870', '2024-09-26 14:32:02', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1839194086470897665', '1823266037671813122', '收入流程', 'Process_payment', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-26 14:43:35', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
ALTER TABLE biz_payment_record ALTER COLUMN biz_payment_record.OBJECT_ID SET DEFAULT '';
ALTER TABLE biz_purchase_order ALTER COLUMN biz_purchase_order.SUPPLIER_ID SET DEFAULT '';



INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1839581867168845826', '1820274778361561090', '采购申请采购审批', NULL, 'Process_procure-Activity_procure_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-27 16:24:30', '1543837863788879870', '2024-09-29 14:51:12', '1543837863788879870');
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1840283106990997505', '1820274778361561090', '采购入库审批', NULL, 'Process_procure_in_warehouse-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-29 14:50:58', '1543837863788879870', NULL, NULL);
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1839194086470897665', '1823266037671813122', '收入流程', 'Process_payment', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-26 14:43:35', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1840310339394699266', '1823266037671813122', '采购入库', 'Process_procure_in_warehouse', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-29 16:39:11', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1840313998736183298', '1823988104788615170', '采购审批', 'Activity_procure_approval', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-29 16:53:43', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1840320538423676930', '0', '数据报表', NULL, NULL, 'MENU', '1548901111999773976', 'CATALOG', '/7246086226690707456', NULL, 'calculator-outlined', NULL, 'TRUE', 6, NULL, 'NOT_DELETE', '2024-09-29 17:19:43', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1840324977356263425', '1840320538423676930', '基本数据', 'bizDataReport', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/bizdatareport/index', 'biz/bizdatareport/index', NULL, NULL, 'TRUE', 1, NULL, 'NOT_DELETE', '2024-09-29 17:37:21', '1543837863788879870', '2024-09-29 17:51:24', '1543837863788879870');
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1839195647221698561', '1820274778361561090', '同意财务收款', NULL, 'Process_payment-Activity_payment_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', '2024-09-26 14:49:48', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` (`ID`, `PARENT_ID`, `TITLE`, `NAME`, `CODE`, `CATEGORY`, `MODULE`, `MENU_TYPE`, `PATH`, `COMPONENT`, `ICON`, `COLOR`, `VISIBLE`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`) VALUES ('1839195868051804162', '1820274778361561090', '收款审批权限', NULL, 'Process_payment-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-26 14:50:40', '1543837863788879870', '2024-09-26 14:50:47', '1543837863788879870');


DROP TABLE IF EXISTS `biz_cc_records`;
CREATE TABLE `biz_cc_records`  (
                                   `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                   `TITLE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标题',
                                   `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程iD',
                                   `PROMOTER_ID` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '发起人ID',
                                   `INSTANCE_ID` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程实例ID',
                                   `CATEGORY` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程类别',
                                   `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息,存放json',
                                   `USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '抄送用户',
                                   `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                   `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                   `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                   `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                   `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                   `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                   PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '抄送记录表' ROW_FORMAT = DYNAMIC;
ALTER TABLE biz_product ADD SPECS  VARCHAR(30)  COMMENT '产品规格';
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1840616261069357057', '1814632267572080642', '产品规格分类', 'PRODUCT_SPECS', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-30 12:54:48', '1543837863788879870', '2024-09-30 13:03:59', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1840616421841223682', '1840616261069357057', '套', 'cover', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-30 12:55:27', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1840616597775499266', '1840616261069357057', '件', 'piece', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-30 12:56:09', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` (`ID`, `PARENT_ID`, `DICT_LABEL`, `DICT_VALUE`, `CATEGORY`, `SORT_CODE`, `EXT_JSON`, `DELETE_FLAG`, `CREATE_TIME`, `CREATE_USER`, `UPDATE_TIME`, `UPDATE_USER`, `TENANT_ID`, `VIEW_STATE`, `EDIT_STATE`) VALUES ('1840616689584619522', '1840616261069357057', '个', 'individual', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-30 12:56:30', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
ALTER TABLE sys_user ADD COLUMN BANK_NAME VARCHAR(50) NOT NULL DEFAULT '' COMMENT '开户行';
ALTER TABLE sys_user ADD COLUMN BANK_ACCOUNT VARCHAR(50) NOT NULL DEFAULT '' COMMENT '开户行账号';
