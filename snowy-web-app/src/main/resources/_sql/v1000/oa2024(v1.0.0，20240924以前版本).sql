/*
 Navicat Premium Data Transfer

 Source Server         : 47.95.5.233
 Source Server Type    : MySQL
 Source Server Version : 50744 (5.7.44-log)
 Source Host           : 47.95.5.233:3306
 Source Schema         : oa2024

 Target Server Type    : MySQL
 Target Server Version : 50744 (5.7.44-log)
 File Encoding         : 65001

 Date: 08/10/2024 09:24:45
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for auth_third_user
-- ----------------------------
DROP TABLE IF EXISTS `auth_third_user`;
CREATE TABLE `auth_third_user`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `THIRD_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '三方用户id',
  `USER_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '系统用户id',
  `AVATAR` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '头像',
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `NICKNAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '昵称',
  `GENDER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '性别',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '三方用户' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of auth_third_user
-- ----------------------------

-- ----------------------------
-- Table structure for biz_cc_records
-- ----------------------------
DROP TABLE IF EXISTS `biz_cc_records`;
CREATE TABLE `biz_cc_records`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `TITLE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标题',
  `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程iD',
  `PROMOTER_ID` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '发起人ID',
  `INSTANCE_ID` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程实例ID',
  `CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程类别',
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

-- ----------------------------
-- Records of biz_cc_records
-- ----------------------------

-- ----------------------------
-- Table structure for biz_expenditure_record
-- ----------------------------
DROP TABLE IF EXISTS `biz_expenditure_record`;
CREATE TABLE `biz_expenditure_record`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `OBJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '对象编号',
  `TARGET_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '支出账号编号',
  `SERIAL_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流水编号',
  `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程实例编号',
  `SETTLEMENT_CATEGORY` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '结算分类',
  `PAYER` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '收款人',
  `BANK_NAME` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `BANK_ACCOUNT` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '银行账户',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `PAYER_TIME` datetime NULL DEFAULT NULL COMMENT '付款时间',
  `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '支出金额',
  `DELETE_FLAG` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '支出记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_expenditure_record
-- ----------------------------

-- ----------------------------
-- Table structure for biz_file_relation
-- ----------------------------
DROP TABLE IF EXISTS `biz_file_relation`;
CREATE TABLE `biz_file_relation`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `OBJECT_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象ID',
  `TARGET_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'fileID',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `FILE_NAME` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '文件名称',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '业务文件关系' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_file_relation
-- ----------------------------

-- ----------------------------
-- Table structure for biz_payment_record
-- ----------------------------
DROP TABLE IF EXISTS `biz_payment_record`;
CREATE TABLE `biz_payment_record`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `OBJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '对象编号',
  `TARGET_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '收款账号编号',
  `SERIAL_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流水编号',
  `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程实例编号',
  `SETTLEMENT_CATEGORY` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '结算分类',
  `PAYER` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '打款款人',
  `BANK_NAME` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '打款银行行',
  `BANK_ACCOUNT` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '银行账户',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `PAYER_TIME` datetime NULL DEFAULT NULL COMMENT '打款时间',
  `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '打款金额',
  `DELETE_FLAG` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '收入记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_payment_record
-- ----------------------------

-- ----------------------------
-- Table structure for biz_product
-- ----------------------------
DROP TABLE IF EXISTS `biz_product`;
CREATE TABLE `biz_product`  (
                                `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                `PRODUCT_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品名称',
                                `PRODUCT_CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品分类',
                                `SAFETY_STOCK` decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '安全库存',
                                `PURCHASE_PRICE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '采购价格',
                                `SALE_PRICE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '销售价格',
                                `MIN_PRICE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '最低售价',
                                `CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '类别 单品 套件',
                                `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                `SPECS` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '产品规格',
                                PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产品' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_product
-- ----------------------------

-- ----------------------------
-- Table structure for biz_purchase_order
-- ----------------------------
DROP TABLE IF EXISTS `biz_purchase_order`;
CREATE TABLE `biz_purchase_order`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `TITLE` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '标题',
  `SETTLEMENT_STATUS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '结算状态',
  `STORAGE_STATUS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '入库状态',
  `SUPPLIER_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '供应商编号',
  `INSTANCE_ID` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程实例ID',
  `DESIRE_PURCHASE_DATE` datetime NULL DEFAULT NULL COMMENT '预期采购时间',
  `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '金额',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息,存放产品json',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '采购单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_purchase_order
-- ----------------------------

-- ----------------------------
-- Table structure for biz_purchase_order_item
-- ----------------------------
DROP TABLE IF EXISTS `biz_purchase_order_item`;
CREATE TABLE `biz_purchase_order_item`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `PURCHASE_ORDER_ID` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主单编号',
  `STORAGE_STATUS` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '入库状态',
  `PRODUCT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品编号',
  `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '金额',
  `NUMBER` int(11) NOT NULL DEFAULT 0 COMMENT '采购数量',
  `UNIT_AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '单价',
  `DISCOUNT_RATE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '优惠率',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息,存放产品json',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '采购子单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_purchase_order_item
-- ----------------------------

-- ----------------------------
-- Table structure for biz_sale_project
-- ----------------------------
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
  `DEAL_AMOUNT` decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '成交次数',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售项目表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_sale_project
-- ----------------------------

-- ----------------------------
-- Table structure for biz_sale_project_invoice
-- ----------------------------
DROP TABLE IF EXISTS `biz_sale_project_invoice`;
CREATE TABLE `biz_sale_project_invoice`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目编号',
  `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '操作编号，存储关联的流水编号',
  `CONSIGNEE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '收货人',
  `LOGISTICS_CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物流类型',
  `PHONE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '联系电话',
  `LOGISTICS_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物流单号',
  `FREIGHT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '运费',
  `FREIGHT_TIME` datetime NULL DEFAULT NULL COMMENT '出库时间',
  `FREIGHT_CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '运费支付方式',
  `UNIT` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '收获单位',
  `ADDRESS` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '收获地址',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '备注',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  `OPERATOR` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '经办人',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '项目产品发货主单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_sale_project_invoice
-- ----------------------------

-- ----------------------------
-- Table structure for biz_sale_project_invoice_item
-- ----------------------------
DROP TABLE IF EXISTS `biz_sale_project_invoice_item`;
CREATE TABLE `biz_sale_project_invoice_item`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `INVOICE_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '物流主单编号',
  `PROJECT_PRODUCT_ITEM_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品子单编号',
  `WAREHOUSES_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '发货仓库库编号',
  `AMOUNT` decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '发货数量',
  `REMARK` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '备注',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '项目产品发货子单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_sale_project_invoice_item
-- ----------------------------

-- ----------------------------
-- Table structure for biz_sale_project_invoicing
-- ----------------------------
DROP TABLE IF EXISTS `biz_sale_project_invoicing`;
CREATE TABLE `biz_sale_project_invoicing`  (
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

-- ----------------------------
-- Records of biz_sale_project_invoicing
-- ----------------------------

-- ----------------------------
-- Table structure for biz_sale_project_payment
-- ----------------------------
DROP TABLE IF EXISTS `biz_sale_project_payment`;
CREATE TABLE `biz_sale_project_payment`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目编号',
  `SERIAL_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流水编号',
  `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程实例编号',
  `DELETE_FLAG` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '收款金额',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `PAYER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '付款人',
  `PAYER_TIME` datetime NULL DEFAULT NULL COMMENT '付款时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '项目收款表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_sale_project_payment
-- ----------------------------

-- ----------------------------
-- Table structure for biz_sale_project_product_item
-- ----------------------------
DROP TABLE IF EXISTS `biz_sale_project_product_item`;
CREATE TABLE `biz_sale_project_product_item`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目编号',
  `PRODUCT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品编号',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '类别',
  `STATE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '状态',
  `NUMBER` decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '数量',
  `DELIVERY` decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '已发货数量',
  `UNIT_PRICE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '单价',
  `DISCOUNT_RATE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '优惠率',
  `PRICE` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '金额',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息,存放产品json',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
  `PROJECT_REISSUE_ORDER_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '补发单编号',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售项目产品子表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_sale_project_product_item
-- ----------------------------

-- ----------------------------
-- Table structure for biz_sale_project_reissue_order
-- ----------------------------
DROP TABLE IF EXISTS `biz_sale_project_reissue_order`;
CREATE TABLE `biz_sale_project_reissue_order`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '项目编号',
  `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '金额',
  `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程实例编号',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '项目补货单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of biz_sale_project_reissue_order
-- ----------------------------

-- ----------------------------
-- Table structure for client_relation
-- ----------------------------
DROP TABLE IF EXISTS `client_relation`;
CREATE TABLE `client_relation`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `OBJECT_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象ID',
  `TARGET_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '目标ID',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '关系' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of client_relation
-- ----------------------------

-- ----------------------------
-- Table structure for client_user
-- ----------------------------
DROP TABLE IF EXISTS `client_user`;
CREATE TABLE `client_user`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `AVATAR` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '头像',
  `SIGNATURE` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '签名',
  `ACCOUNT` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账号',
  `PASSWORD` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `NICKNAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '昵称',
  `GENDER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '性别',
  `AGE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '年龄',
  `BIRTHDAY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '出生日期',
  `NATION` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '民族',
  `NATIVE_PLACE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '籍贯',
  `HOME_ADDRESS` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '家庭住址',
  `MAILING_ADDRESS` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '通信地址',
  `ID_CARD_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '证件类型',
  `ID_CARD_NUMBER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '证件号码',
  `CULTURE_LEVEL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文化程度',
  `POLITICAL_OUTLOOK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '政治面貌',
  `COLLEGE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '毕业院校',
  `EDUCATION` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '学历',
  `EDU_LENGTH` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '学制',
  `DEGREE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '学位',
  `PHONE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机',
  `EMAIL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `HOME_TEL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '家庭电话',
  `OFFICE_TEL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '办公电话',
  `EMERGENCY_CONTACT` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '紧急联系人',
  `EMERGENCY_PHONE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '紧急联系人电话',
  `EMERGENCY_ADDRESS` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '紧急联系人地址',
  `LAST_LOGIN_IP` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上次登录ip',
  `LAST_LOGIN_ADDRESS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上次登录地点',
  `LAST_LOGIN_TIME` datetime NULL DEFAULT NULL COMMENT '上次登录时间',
  `LAST_LOGIN_DEVICE` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '上次登录设备',
  `LATEST_LOGIN_IP` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最新登录ip',
  `LATEST_LOGIN_ADDRESS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最新登录地点',
  `LATEST_LOGIN_TIME` datetime NULL DEFAULT NULL COMMENT '最新登录时间',
  `LATEST_LOGIN_DEVICE` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '最新登录设备',
  `USER_STATUS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户状态',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = 'C端用户' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of client_user
-- ----------------------------

-- ----------------------------
-- Table structure for customer
-- ----------------------------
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
                             `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
                             `DEAL_AMOUNT` decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '成交次数',
                             PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '客户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of customer
-- ----------------------------

-- ----------------------------
-- Table structure for customer_follow_up
-- ----------------------------
DROP TABLE IF EXISTS `customer_follow_up`;
CREATE TABLE `customer_follow_up`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `CUSTOMER_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `FOLLOW_UP_TIME` datetime NOT NULL COMMENT '跟进时间',
  `CONTENT` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '内容',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息 存放附件',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '客户跟踪记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of customer_follow_up
-- ----------------------------

-- ----------------------------
-- Table structure for delivery_record
-- ----------------------------
DROP TABLE IF EXISTS `delivery_record`;
CREATE TABLE `delivery_record`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `WAREHOUSES_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '仓库编号',
  `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程编号',
  `PRODUCT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品编号',
  `AMOUNT` decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '出库数量',
  `CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '出库类型',
  `PROCESS_CATEGORY` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '流程分类',
  `OPERATOR` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '经办人',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '0' COMMENT '备注',
  `DELIVERY_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '仓库出入库单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of delivery_record
-- ----------------------------

-- ----------------------------
-- Table structure for dev_config
-- ----------------------------
DROP TABLE IF EXISTS `dev_config`;
CREATE TABLE `dev_config`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `CONFIG_KEY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '配置键',
  `CONFIG_VALUE` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '配置值',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '配置' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of dev_config
-- ----------------------------
INSERT INTO `dev_config` VALUES ('1554740179362967455', 'SNOWY_SYS_LOGO', 'data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABQAAAAVCAYAAABG1c6oAAAACXBIWXMAAC4jAAAuIwF4pT92AAAE5UlEQVR42nVVfWxTVRS/b93QbcA6GF8SYGAChDjFGI1B/jBRpjLEoHEamSSIEkSY8rFu3fruve+rr+1rWTvW176yxWBgGoxGR8AEJNEgxiAxxoiiQREYCOI+GGMIrO95zisFlfjHTU/vved3fufcc36PcM5JfjFcjMGv5AnxZkJzNuHub+6cMu7RmZ8wSfLg3X/647ptg1FKqKyVPtt2ICAzkXAqQpBcIAggBGkTeS6xv6lRjU2VaIsb5F+A+cics5sMFYkSrzX058LEYdOgm4nIeIHIJI8hbiKLY/t8JR22Iyqhci4GCP0fQIG7DJChCyxUtJ//nmxznGWxPetU2kxw1Rm7XiQZxynPDPdRNVTOxBz7GyUREItgWhIsyiXBrR+jaBdUtP/xA0lnR4SMbb+hJas2aonZRZmRqyRlZysyQxcAcFyuHMy9jxgITDYo8coGNTZNFf1EBFCOgJAiMDxK0raNjF4Nvf3oqui7zyBjALQnWv2/MUUrRUD0Uamf+ACjhat3kNWyWTUtefbbzcG2uZrYBPViRFLUYi+wQGcCDNeGOxfWhQEQbAwyLjVwWpIkqCsXgqKP1IesByuTp7+SRH8B2ShFpxSYV4cmWH0nRDk4URJbiMxZ4WNtXyaQHa63jM5HarUdi/P/H098YciMCvjKLUpoijd96dzY1KVzUclPyHo5PmtscuAUsRyn0uw5zGW1nFFR0KE9no91rxE6HedNo3NhbeTDFYUd9shy4/06HVLEO0xWvTPMM0fQd7LV+0tIgRrWy62VJeal3yGVLB5Utf+0W2GBghYmFxmBjZjOw7PMnq+rzOOf+rTWOXqggQSYVAiPWThv68970Qd9x6UHTmkyE0i9Ep9Zkhw8e/Mgc7mXqnqZEmjC1Ec92XqACnBWnB7ur4u8V4vMFWghnxTyFplXBlwiaccZDzUPamoJWQ+vXOoyREDHmbRt6LyiKMUN6pY5d5unDpEOx3kh1r363uSx3fjKC9qOdFBJGe/nWin4ncsRcZyy9NAFKFcxpjxjdPJiD7HgBVNQi8zFnkYd6poaPIOXBSt7fa2eeag6cShGrOwI7s02Tx6kSrBsNAK6RGy7zBruV0PGJNIY61xwp3XtCjYsHky2+k9uCKXv96SuDQspAABWr2/Z+fQT8c9VbBvcm5QZOE316NSy1MUzOSLZkVEZ22GRxCyi6JHp88wTn+WpT073nWiMpO4rSf816EaHlNfEupY8Fd3nc9sG9ipSvccDmjGlIg2Z4R3wnW6e/YbLipfggCtc9CyNfbJpFIzWGCh+wEjeMzYDgFACZPhadGdNdXjPOndS8AFSMCl69C4vzDQGWRQ/GJYkXgyTI7gzjLoXFhtIvZ56YEHyu64GfevcMamhC5DedbLNtlcZXUuWte6tRxv3yq3Lvf5gfOb85I8fvxLaXh0B3xsaQG6KJ8xkAbaDxpoJTEz5BAsfCifDzq6M7KhZHvtoJdpuE6f7fg3AHYVTokEboa8rgSgOOfm5JUEgDDBSImmAJq5qP9aNNXw53LX0pciuWrTnbz36QbNqzJBoIK/uAmppXvFvSf8NkeU5mXebN0wbSc2W/Y2rwtsXrdDfqa6JHxDD1Edk2pzTTp4nwnLE/vsJyEl97hLUwxPgclFE3ExUSE0FFUc7ACOJ+ucCMX7bJ+Rv+yglcdlNWbUAAAAASUVORK5CYII=', 'SYS_BASE', '系统LOGO', 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967456', 'SNOWY_SYS_NAME', '福地科技', 'SYS_BASE', '系统名称', 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967457', 'SNOWY_SYS_VERSION', 'V2.0.0', 'SYS_BASE', '系统版本', 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967458', 'SNOWY_SYS_COPYRIGHT', 'Snowy ©2022 Created by OA 2024', 'SYS_BASE', '系统版权', 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967459', 'SNOWY_SYS_COPYRIGHT_URL', 'https://www.xiaonuo.vip', 'SYS_BASE', '系统版权链接地址', 5, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967462', 'SNOWY_SYS_DEFAULT_CAPTCHA_OPEN', 'false', 'SYS_BASE', '登录验证码开关', 8, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967463', 'SNOWY_SYS_DEFAULT_FILE_ENGINE', 'LOCAL', 'SYS_BASE', '默认文件存储引擎', 9, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967464', 'SNOWY_SYS_DEFAULT_PASSWORD', '123456', 'SYS_BASE', '默认用户密码', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967465', 'SNOWY_SYS_DEFAULT_DESCRRIPTION', '福地科技oa', 'SYS_BASE', '系统描述', 11, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967466', 'SNOWY_SYS_DEFAULT_WORKBENCH_DATA', '{\"shortcut\":[]}', 'SYS_BASE', '系统默认工作台数据', 12, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967558', 'SNOWY_THIRD_GITEE_CLIENT_ID', 'GiteeClientId', 'THIRD_GITEE', 'GiteeClientId', 13, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967559', 'SNOWY_THIRD_GITEE_CLIENT_SECRET', 'GiteeClientSecret', 'THIRD_GITEE', 'GiteeClientSecret', 14, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967560', 'SNOWY_THIRD_GITEE_REDIRECT_URL', 'http://localhost:81/callback?platform=gitee', 'THIRD_GITEE', 'Gitee重定向地址', 15, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967561', 'SNOWY_THIRD_WECHAT_CLIENT_ID', 'WechatClientId', 'THIRD_WECHAT', 'WechatClientId', 16, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967562', 'SNOWY_THIRD_WECHAT_CLIENT_SECRET', 'WechatClientSecret', 'THIRD_WECHAT', 'WechatClientSecret', 17, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967563', 'SNOWY_THIRD_WECHAT_REDIRECT_URL', 'Wechat重定向地址', 'THIRD_WECHAT', 'Wechat重定向地址', 18, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967564', 'SNOWY_FILE_LOCAL_FOLDER_FOR_WINDOWS', 'D:/defaultUploadFolder', 'FILE_LOCAL', '本地文件Windows存储位置', 19, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967565', 'SNOWY_FILE_LOCAL_FOLDER_FOR_UNIX', '/defaultUploadFolder', 'FILE_LOCAL', '本地文件Linux存储位置', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967566', 'SNOWY_FILE_TENCENT_SECRET_ID', '腾讯云文件SecretId', 'FILE_TENCENT', '腾讯云文件SecretId', 21, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967567', 'SNOWY_FILE_TENCENT_SECRET_KEY', '腾讯云文件SecretKey', 'FILE_TENCENT', '腾讯云文件SecretKey', 22, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967568', 'SNOWY_FILE_TENCENT_REGION_ID', '腾讯云文件RegionId', 'FILE_TENCENT', '腾讯云文件RegionId', 23, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967569', 'SNOWY_FILE_TENCENT_DEFAULT_BUCKET_NAME', 'defaultbucket', 'FILE_TENCENT', '腾讯云文件默认存储桶', 24, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967570', 'SNOWY_FILE_ALIYUN_ACCESS_KEY_ID', '阿里云文件AccessKeyId', 'FILE_ALIYUN', '阿里云文件AccessKeyId', 25, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967571', 'SNOWY_FILE_ALIYUN_ACCESS_KEY_SECRET', '阿里云文件AccessKeySecret', 'FILE_ALIYUN', '阿里云文件AccessKeySecret', 26, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967572', 'SNOWY_FILE_ALIYUN_END_POINT', '阿里云文件EndPoint', 'FILE_ALIYUN', '阿里云文件EndPoint', 27, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967573', 'SNOWY_FILE_ALIYUN_DEFAULT_BUCKET_NAME', 'defaultbucket', 'FILE_ALIYUN', '阿里云文件默认存储桶', 28, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967574', 'SNOWY_FILE_MINIO_ACCESS_KEY', 'MINIO文件AccessKey', 'FILE_MINIO', 'MINIO文件AccessKey', 29, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967575', 'SNOWY_FILE_MINIO_SECRET_KEY', 'MINIO文件SecetKey', 'FILE_MINIO', 'MINIO文件SecetKey', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967576', 'SNOWY_FILE_MINIO_END_POINT', 'MINIO文件EndPoint', 'FILE_MINIO', 'MINIO文件EndPoint', 31, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967577', 'SNOWY_FILE_MINIO_DEFAULT_BUCKET_NAME', 'defaultbucket', 'FILE_MINIO', 'MINIO文件默认存储桶', 32, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967578', 'SNOWY_EMAIL_LOCAL_FROM', '本地邮件发件账号', 'EMAIL_LOCAL', '本地邮件发件账号', 33, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967579', 'SNOWY_EMAIL_LOCAL_PASSWORD', '本地邮件发件密码', 'EMAIL_LOCAL', '本地邮件发件密码', 34, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967580', 'SNOWY_EMAIL_TENCENT_SECRET_ID', '腾讯云邮件SecretId', 'EMAIL_TENCENT', '腾讯云邮件SecretId', 35, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967581', 'SNOWY_EMAIL_TENCENT_SECRET_KEY', '腾讯云邮件SecretKey', 'EMAIL_TENCENT', '腾讯云邮件SecretKey', 36, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967582', 'SNOWY_EMAIL_TENCENT_REGION_ID', '腾讯云邮件RegionId', 'EMAIL_TENCENT', '腾讯云邮件RegionId', 37, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967583', 'SNOWY_EMAIL_ALIYUN_ACCESS_KEY_ID', '阿里云邮件AccessKeyId', 'EMAIL_ALIYUN', '阿里云邮件AccessKeyId', 38, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967584', 'SNOWY_EMAIL_ALIYUN_ACCESS_KEY_SECRET', '阿里云邮件AccessKeySecret', 'EMAIL_ALIYUN', '阿里云邮件AccessKeySecret', 39, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967585', 'SNOWY_EMAIL_ALIYUN_REGION_ID', '阿里云邮件RegionId', 'EMAIL_ALIYUN', '阿里云邮件RegionId', 40, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967586', 'SNOWY_SMS_TENCENT_SECRET_ID', '腾讯云短信SecretId', 'SMS_TENCENT', '腾讯云短信SecretId', 41, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967587', 'SNOWY_SMS_TENCENT_SECRET_KEY', '腾讯云短信SecretKey', 'SMS_TENCENT', '腾讯云短信SecretKey', 42, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967588', 'SNOWY_SMS_TENCENT_REGION_ID', '腾讯云短信RegionId', 'SMS_TENCENT', '腾讯云短信RegionId', 43, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967589', 'SNOWY_SMS_TENCENT_DEFAULT_SDK_APP_ID', '腾讯云短信默认SdkAppId', 'SMS_TENCENT', '腾讯云短信默认SdkAppId', 44, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967590', 'SNOWY_SMS_TENCENT_DEFAULT_SIGN_NAME', '腾讯云短信默认签名', 'SMS_TENCENT', '腾讯云短信默认签名', 45, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967591', 'SNOWY_SMS_ALIYUN_ACCESS_KEY_ID', '阿里云短信AccessKeyId', 'SMS_ALIYUN', '阿里云短信AccessKeyId', 46, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967592', 'SNOWY_SMS_ALIYUN_ACCESS_KEY_SECRET', '阿里云短信AccessKeySecret', 'SMS_ALIYUN', '阿里云短信AccessKeySecret', 47, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967593', 'SNOWY_SMS_ALIYUN_END_POINT', '阿里云短信EndPoint', 'SMS_ALIYUN', '阿里云短信EndPoint', 48, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967594', 'SNOWY_SMS_ALIYUN_DEFAULT_SIGN_NAME', '阿里云短信默认签名', 'SMS_ALIYUN', '阿里云短信默认签名', 49, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967595', 'SNOWY_SMS_XIAONUO_ACCESS_KEY_ID', '小诺短信账号Id', 'SMS_XIAONUO', '小诺短信账号Id', 50, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967596', 'SNOWY_SMS_XIAONUO_ACCESS_KEY_SECRET', '小诺短信账号Secret', 'SMS_XIAONUO', '小诺短信账号', 51, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967597', 'SNOWY_SMS_XIAONUO_REQUEST_URL', '小诺短信服务URL', 'SMS_XIAONUO', '小诺短信服务URL', 52, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `dev_config` VALUES ('1554740179362967598', 'SNOWY_SMS_XIAONUO_DEFAULT_SIGN_NAME', '小诺短信签名', 'SMS_XIAONUO', '小诺短信签名', 53, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for dev_dict
-- ----------------------------
DROP TABLE IF EXISTS `dev_dict`;
CREATE TABLE `dev_dict`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `PARENT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '父id',
  `DICT_LABEL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '字典文字',
  `DICT_VALUE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '字典值',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  `VIEW_STATE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '业务字典可见状态',
  `EDIT_STATE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT 'NOT_EDIT' COMMENT '业务字典可见状态',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '字典' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of dev_dict
-- ----------------------------
INSERT INTO `dev_dict` VALUES ('1543839774776291330', '0', '用户性别类型', 'GENDER', 'FRM', 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1543839901037424642', '1543839774776291330', '男', '男', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1543840033980084226', '1543839774776291330', '女', '女', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1543860103661809666', '0', '系统菜单类型', 'MENU_TYPE', 'FRM', 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1543860239020388354', '1543860103661809666', '目录', 'CATALOG', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1543860305508495361', '1543860103661809666', '菜单', 'MENU', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1543860423485878274', '1543860103661809666', '内链', 'IFRAME', 'FRM', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1543860477512708098', '1543860103661809666', '外链', 'LINK', 'FRM', 40, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1544329873407946753', '0', '系统通用状态', 'COMMON_STATUS', 'FRM', 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1545397556652027906', '1544329873407946753', '启用', 'ENABLE', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1545397556652027907', '1544329873407946753', '停用', 'DISABLED', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547207669861064706', '0', '系统角色分类', 'ROLE_CATEGORY', 'FRM', 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547207891009937409', '1547207669861064706', '全局', 'GLOBAL', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547207990075203585', '1547207669861064706', '机构', 'ORG', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547227094995705858', '0', '系统机构分类', 'ORG_CATEGORY', 'FRM', 5, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547227670693289985', '1547227094995705858', '部门', 'DEPT', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547228161267474434', '1547227094995705858', '公司', 'COMPANY', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547409689434742786', '0', '系统职位分类', 'POSITION_CATEGORY', 'FRM', 6, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547409794837602305', '1547409689434742786', '高层', 'HIGH', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547409844779180033', '1547409689434742786', '中层', 'MIDDLE', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547409906406088706', '1547409689434742786', '基层', 'LOW', 'FRM', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658113', '0', '用户民族类型', 'NATION', 'FRM', 7, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658114', '1547641470701658113', '汉族', '汉族', 'FRM', 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658115', '1547641470701658113', '壮族', '壮族', 'FRM', 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658116', '1547641470701658113', '回族', '回族', 'FRM', 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658117', '1547641470701658113', '满族', '满族', 'FRM', 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658118', '1547641470701658113', '维吾尔族', '维吾尔族', 'FRM', 5, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658119', '1547641470701658113', '苗族', '苗族', 'FRM', 6, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658120', '1547641470701658113', '彝族', '彝族', 'FRM', 7, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658121', '1547641470701658113', '土家族', '土家族', 'FRM', 8, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658122', '1547641470701658113', '藏族', '藏族', 'FRM', 9, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658123', '1547641470701658113', '蒙古族', '蒙古族', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658124', '1547641470701658113', '侗族', '侗族', 'FRM', 11, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658125', '1547641470701658113', '布依族', '布依族', 'FRM', 12, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658126', '1547641470701658113', '瑶族', '瑶族', 'FRM', 13, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658127', '1547641470701658113', '白族', '白族', 'FRM', 14, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658128', '1547641470701658113', '朝鲜族', '朝鲜族', 'FRM', 15, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658129', '1547641470701658113', '哈尼族', '哈尼族', 'FRM', 16, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658130', '1547641470701658113', '黎族', '黎族', 'FRM', 17, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658131', '1547641470701658113', '哈萨克族', '哈萨克族', 'FRM', 18, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658132', '1547641470701658113', '傣族', '傣族', 'FRM', 19, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658133', '1547641470701658113', '畲族', '畲族', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658134', '1547641470701658113', '傈僳族', '傈僳族', 'FRM', 21, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658135', '1547641470701658113', '东乡族', '东乡族', 'FRM', 22, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658136', '1547641470701658113', '仡佬族', '仡佬族', 'FRM', 23, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658137', '1547641470701658113', '拉祜族', '拉祜族', 'FRM', 24, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658138', '1547641470701658113', '佤族', '佤族', 'FRM', 25, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658139', '1547641470701658113', '水族', '水族', 'FRM', 26, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658140', '1547641470701658113', '纳西族', '纳西族', 'FRM', 27, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658141', '1547641470701658113', '羌族', '羌族', 'FRM', 28, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658142', '1547641470701658113', '土族', '土族', 'FRM', 29, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658143', '1547641470701658113', '仫佬族', '仫佬族', 'FRM', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658144', '1547641470701658113', '锡伯族', '锡伯族', 'FRM', 31, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658145', '1547641470701658113', '柯尔克孜族', '柯尔克孜族', 'FRM', 32, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658146', '1547641470701658113', '景颇族', '景颇族', 'FRM', 33, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658147', '1547641470701658113', '达斡尔族', '达斡尔族', 'FRM', 34, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658148', '1547641470701658113', '撒拉族', '撒拉族', 'FRM', 35, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658149', '1547641470701658113', '布朗族', '布朗族', 'FRM', 36, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658150', '1547641470701658113', '毛南族', '毛南族', 'FRM', 37, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658151', '1547641470701658113', '塔吉克族', '塔吉克族', 'FRM', 38, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658152', '1547641470701658113', '普米族', '普米族', 'FRM', 39, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658153', '1547641470701658113', '阿昌族', '阿昌族', 'FRM', 40, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658154', '1547641470701658113', '怒族', '怒族', 'FRM', 41, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658155', '1547641470701658113', '鄂温克族', '鄂温克族', 'FRM', 42, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658156', '1547641470701658113', '京族', '京族', 'FRM', 43, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658157', '1547641470701658113', '基诺族', '基诺族', 'FRM', 44, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658158', '1547641470701658113', '德昂族', '德昂族', 'FRM', 45, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658159', '1547641470701658113', '保安族', '保安族', 'FRM', 46, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658160', '1547641470701658113', '俄罗斯族', '俄罗斯族', 'FRM', 47, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658161', '1547641470701658113', '裕固族', '裕固族', 'FRM', 48, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658162', '1547641470701658113', '乌孜别克族', '乌孜别克族', 'FRM', 49, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658163', '1547641470701658113', '门巴族', '门巴族', 'FRM', 50, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658164', '1547641470701658113', '鄂伦春族', '鄂伦春族', 'FRM', 51, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658165', '1547641470701658113', '独龙族', '独龙族', 'FRM', 52, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658166', '1547641470701658113', '赫哲族', '赫哲族', 'FRM', 53, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658167', '1547641470701658113', '高山族', '高山族', 'FRM', 54, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658168', '1547641470701658113', '珞巴族', '珞巴族', 'FRM', 55, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1547641470701658169', '1547641470701658113', '塔塔尔族 ', '塔塔尔族 ', 'FRM', 56, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1549019269252104194', '0', '登录设备类型', 'AUTH_DEVICE_TYPE', 'FRM', 8, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1549019748883349506', '1549019269252104194', 'PC端', 'PC', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1549019813924421634', '1549019269252104194', '移动端', 'APP', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1549019864537088002', '1549019269252104194', '小程序', 'MINI', 'FRM', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554678566166323202', '0', '系统字典分类', 'DICT_CATEGORY', 'FRM', 9, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554678761742524417', '1554678566166323202', '框架', 'FRM', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554678863617974273', '1554678566166323202', '业务', 'BIZ', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554679788378120194', '0', '短信发送引擎', 'SMS_ENGINE', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554679872054484993', '1554679788378120194', '阿里云', 'ALIYUN', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554679958398427138', '1554679788378120194', '腾讯云', 'TENCENT', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554679958398427139', '1554679788378120194', '腾讯云', 'XIAONUO', 'FRM', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554726376265744386', '0', '文件上传引擎', 'FILE_ENGINE', 'FRM', 11, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554726639571566593', '1554726376265744386', '本地', 'LOCAL', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554726696068841474', '1554726376265744386', '阿里云', 'ALIYUN', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554726762338844674', '1554726376265744386', '腾讯云', 'TENCENT', 'FRM', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1554726830844411905', '1554726376265744386', 'MINIO', 'MINIO', 'FRM', 40, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1556317797993218049', '0', '邮件发送引擎', 'EMAIL_ENGINE', 'FRM', 12, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1556319651447767041', '1556317797993218049', '本地', 'LOCAL', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1556319726962016258', '1556317797993218049', '阿里云', 'ALIYUN', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1556319786349166593', '1556317797993218049', '腾讯云', 'TENCENT', 'FRM', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1559942543251079169', '0', '系统通用开关', 'COMMON_SWITCH', 'FRM', 13, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1559942706694717442', '1559942543251079169', '开', 'true', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1559942777674924034', '1559942543251079169', '关', 'false', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560306347516461058', '0', '用户证件类型', 'IDCARD_TYPE', 'FRM', 14, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560306502135283714', '1560306347516461058', '身份证', '身份证', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560306768913989633', '1560306347516461058', '出生证', '出生证', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560307009365049346', '1560306347516461058', '军官证', '军官证', 'FRM', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560307180937248769', '1560306347516461058', '护照', '护照', 'FRM', 40, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560309358598914050', '0', '通用文化程度', 'CULTURE_LEVEL', 'FRM', 15, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560309494892822530', '1560309358598914050', '小学', '小学', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560309602136981505', '1560309358598914050', '中学', '中学', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560309700136894465', '1560309358598914050', '高中', '高中', 'FRM', 30, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560309744118366209', '1560309358598914050', '中专', '中专', 'FRM', 40, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560309783037313026', '1560309358598914050', '大专', '大专', 'FRM', 50, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560309816423972866', '1560309358598914050', '本科', '本科', 'FRM', 60, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560309855661686785', '1560309358598914050', '硕士研究生', '硕士研究生', 'FRM', 70, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560310085471797250', '1560309358598914050', '博士研究生', '博士研究生', 'FRM', 80, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560338934867791874', '0', '定时任务分类', 'JOB_CATEGORY', 'FRM', 16, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560339092900777985', '1560338934867791874', '框架', 'FRM', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560339156134105089', '1560338934867791874', '业务', 'BIZ', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560342111344234497', '0', '定时任务状态', 'JOB_STATUS', 'FRM', 17, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560342186812346370', '1560342111344234497', '运行', 'RUNNING', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1560342250096005121', '1560342111344234497', '停止', 'STOPPED', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1561595062998102017', '0', '三方用户分类', 'THIRD_CATEGORY', 'FRM', 18, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1561595252714860545', '1561595062998102017', '码云GITEE', 'GITEE', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1561595322336112641', '1561595062998102017', '微信WECHAT', 'WECHAT', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1567580351742619650', '0', '系统消息类型', 'MESSAGE_CATEGORY', 'FRM', 19, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1567580424270524418', '1567580351742619650', '系统', 'SYS', 'FRM', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1567580487684206594', '1567580351742619650', '业务', 'BIZ', 'FRM', 20, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1619343323218432002', '0', '移动菜单状态', 'MOBILE_STATUS', 'FRM', 93, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1619343680636047362', '1619343323218432002', '可用', 'ENABLE', 'FRM', 94, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1619343846382358529', '1619343323218432002', '不可用', 'DISABLED', 'FRM', 96, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1619344256295882753', '0', '移动菜单规则', 'MOBILE_REG_TYPE', 'FRM', 97, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1619344428111351809', '1619344256295882753', '正规则', 'YES', 'FRM', 98, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1619344504456073218', '1619344256295882753', '反规则', 'NO', 'FRM', 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1728459107437219842', '0', '系统菜单可见', 'MENU_VISIBLE', 'FRM', 100, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1728459178341928962', '1728459107437219842', '显示', 'TRUE', 'FRM', 101, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1728459493170581505', '1728459107437219842', '隐藏', 'FALSE', 'FRM', 102, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813112475623182337', '0', '客户字典分类', 'CUSTOMER', 'FRM', 2, NULL, 'NOT_DELETE', '2024-07-16 15:24:35', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813112611396997122', '1813112475623182337', '客户来源分类', 'CUSTOMER_SOURCE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-16 15:25:07', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813112817299574785', '1813112475623182337', '客户类型分类', 'CUSTOMER_TYPE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-16 15:25:56', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813112902037098498', '1813112611396997122', '电话联系', 'PHONE_CONTACT', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-16 15:26:17', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813113048720297985', '1813112611396997122', '微信或公众号', 'WEIXIN_CONTACT', 'FRM', 2, NULL, 'NOT_DELETE', '2024-07-16 15:26:52', '1543837863788879870', '2024-07-16 15:26:57', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813113156362915842', '1813112611396997122', '网站咨询', 'WEB_CONTACT', 'FRM', 3, NULL, 'NOT_DELETE', '2024-07-16 15:27:17', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813113320678969346', '1813112611396997122', '淘宝京东电商', 'TAOBAO_JD_CONTACT', 'FRM', 3, NULL, 'NOT_DELETE', '2024-07-16 15:27:56', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813113569061457922', '1813112611396997122', '展会', 'EXHIBITION_CONTACT', 'FRM', 3, NULL, 'NOT_DELETE', '2024-07-16 15:28:56', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813113737269825537', '1813112611396997122', '客户推荐', 'CUSTOMER_CONTACT', 'FRM', 3, NULL, 'NOT_DELETE', '2024-07-16 15:29:36', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813113915510968321', '1813112611396997122', '中标信息', 'BID', 'FRM', 3, NULL, 'NOT_DELETE', '2024-07-16 15:30:18', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813114052190752769', '1813112817299574785', '老客户', 'OLD', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-16 15:30:51', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1813114261893369858', '1813112817299574785', '同行', 'COLLEAGUE', 'FRM', 4, NULL, 'NOT_DELETE', '2024-07-16 15:31:41', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1814632267572080642', '0', '产品字典分类', 'PRODUCT_DICT', 'FRM', 4, NULL, 'NOT_DELETE', '2024-07-20 20:03:41', '1543837863788879870', '2024-07-20 20:04:37', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1814632590755786754', '1814632267572080642', '产品系统分类', 'PRODUCT_SYS_TYPE', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-20 20:04:59', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1814632680148987906', '1814632267572080642', '产品通用分类', 'PRODUCT_TYPE', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-20 20:05:20', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1814632861477138434', '1814632590755786754', '单品', 'SINGLE_PRODUCT', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-20 20:06:03', '1543837863788879870', '2024-07-20 20:06:20', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1814633091622793217', '1814632590755786754', '套件', 'KIT_PRODUCT', 'FRM', 2, NULL, 'NOT_DELETE', '2024-07-20 20:06:58', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1814633285437386753', '1814632680148987906', '硬件', 'HARD_WARE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-20 20:07:44', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816785552869478402', '0', '销售项目字典', 'SALE_PROJECT', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-26 18:40:05', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816785707253420033', '1816785552869478402', '项目显示状态', 'SALE_PROJECT_VISIBILITY', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-26 18:40:42', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816792443808960513', '1816785707253420033', '公共', 'PUBLIC', 'FRM', 100, NULL, 'NOT_DELETE', '2024-07-26 19:07:28', '1543837863788879870', '2024-09-03 15:14:03', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816792574679633922', '1816785707253420033', '私有', 'PRIVATE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-26 19:07:59', '1543837863788879870', '2024-09-03 15:13:58', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816792759807823873', '1816785552869478402', '项目状态', 'SALE_PROJECT_STATE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-26 19:08:43', '1543837863788879870', '2024-07-26 19:08:50', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816795063822897154', '1816792759807823873', '跟进中', 'FOLLOW', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-26 19:17:52', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816795604506431489', '1816792759807823873', '已完成', 'COMPLETED', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-26 19:20:01', '1543837863788879870', '2024-07-27 09:15:40', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816795808941002754', '1816792759807823873', '审核中', 'PENDING_APPROVAL', 'FRM', 2, NULL, 'NOT_DELETE', '2024-07-26 19:20:50', '1543837863788879870', '2024-07-27 09:15:28', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816796859626737665', '1816792759807823873', '部分发货', 'PARTIALLY_SHIPPED', 'FRM', 2, NULL, 'NOT_DELETE', '2024-07-26 19:25:00', '1543837863788879870', '2024-07-27 09:16:20', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816797134051659778', '1816792759807823873', '已发货', 'SHIPPED', 'FRM', 3, NULL, 'NOT_DELETE', '2024-07-26 19:26:06', '1543837863788879870', '2024-07-27 09:15:50', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816797899201761281', '1816785552869478402', '项目付款状态', 'SALE_PROJECT_PLAY_STATE', 'FRM', 3, NULL, 'NOT_DELETE', '2024-07-26 19:29:08', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816798008916365313', '1816797899201761281', '未付款', 'UNPAID', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-26 19:29:34', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816798187677601794', '1816797899201761281', '部分付款', 'PARTIALLY_PAID', 'FRM', 2, NULL, 'NOT_DELETE', '2024-07-26 19:30:17', '1543837863788879870', '2024-07-26 19:30:44', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1816798271026810881', '1816797899201761281', '已付款', 'PAID', 'FRM', 3, NULL, 'NOT_DELETE', '2024-07-26 19:30:37', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817006331292880898', '1816785552869478402', '销售项目分类', 'PROJECT_CATEGORY', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-27 09:17:22', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817006658989658114', '1817006331292880898', '直采', 'DIRECT', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-27 09:18:41', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817007736862871553', '1817006331292880898', '默认', 'DEFAULT', 'FRM', 0, NULL, 'NOT_DELETE', '2024-07-27 09:22:58', '1543837863788879870', '2024-07-27 09:23:11', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817026077925117953', '1816792759807823873', '已作废', 'DISCARD', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-27 10:35:50', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817123528640118785', '1816785552869478402', '项目状态颜色字典', 'SALE_PROJECT_STATE_COLOR', 'FRM', 0, NULL, 'NOT_DELETE', '2024-07-27 17:03:04', '1543837863788879870', '2024-07-27 17:07:23', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817124099849797633', '1817123528640118785', 'processing', 'FOLLOW', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-27 17:05:21', '1543837863788879870', '2024-07-27 17:05:54', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817124581100044290', '1817123528640118785', 'default', 'PENDING_APPROVAL', 'FRM', 2, NULL, 'NOT_DELETE', '2024-07-27 17:07:15', '1543837863788879870', '2024-07-27 17:07:30', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817125126401507330', '1817123528640118785', 'warning', 'PARTIALLY_SHIPPED', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-27 17:09:25', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817125687846846465', '1816792759807823873', '待发货', 'WAIT_DELIVER', 'FRM', 2, NULL, 'NOT_DELETE', '2024-07-27 17:11:39', '1543837863788879870', '2024-07-27 17:11:49', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817127559626309633', '1817123528640118785', 'orange', 'WAIT_DELIVER', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-27 17:19:05', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817128063441911809', '1817123528640118785', 'green', 'SHIPPED', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-27 17:21:06', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817128132752785410', '1817123528640118785', 'success', 'COMPLETED', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-27 17:21:22', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817128179586383874', '1817123528640118785', 'error', 'DISCARD', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-27 17:21:33', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817731159499010050', '1816785552869478402', '销售项目跟进类别', 'FOLLOW_UP_CATEGORY', 'FRM', 5, NULL, 'NOT_DELETE', '2024-07-29 09:17:35', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1817731302675771394', '1817731159499010050', '电话跟进', 'PHONE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-29 09:18:09', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1818181171274067969', '1816785552869478402', '项目子表状态', 'SALE_PROJECT_ITEM_STATE', 'FRM', 6, NULL, 'NOT_DELETE', '2024-07-30 15:05:46', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1818181368435716098', '1818181171274067969', '跟进中', 'FOLLOW', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-30 15:06:33', '1543837863788879870', '2024-07-30 15:07:56', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1818181691783000065', '1818181171274067969', '待发货', 'WAIT_DELIVER', 'FRM', 2, NULL, 'NOT_DELETE', '2024-07-30 15:07:50', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1818181821085003778', '1818181171274067969', '已发货', 'SHIPPED', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-30 15:08:21', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1818182034587660290', '1816785552869478402', '项目子表分类', 'SALE_PROJECT_ITEM_CATEGORY', 'FRM', 7, NULL, 'NOT_DELETE', '2024-07-30 15:09:12', '1543837863788879870', '2024-07-30 15:10:10', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1818182214418444290', '1818182034587660290', '初始', 'INIT', 'FRM', 1, NULL, 'NOT_DELETE', '2024-07-30 15:09:55', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1818230091824062466', '1814632267572080642', '产品系统分类颜色', 'PRODUCT_SYS_TYPE_COLOR', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-30 18:20:10', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1818230213165277185', '1818230091824062466', 'blue', 'SINGLE_PRODUCT', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-30 18:20:39', '1543837863788879870', '2024-07-30 18:22:02', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1818230526525923330', '1818230091824062466', 'purple', 'KIT_PRODUCT', 'FRM', 99, NULL, 'NOT_DELETE', '2024-07-30 18:21:53', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1821844127645872129', '0', '审批流程字典', 'APPROVAL_PROCESS', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-09 17:41:03', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1821844201499176962', '1823265797149450242', '进行中', 'progress', 'FRM', 3, NULL, 'NOT_DELETE', '2024-08-09 17:41:21', '1543837863788879870', '2024-08-20 11:10:32', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1823265797149450242', '1821844127645872129', '流程状态', 'progress_state', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-13 15:50:15', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1823266037671813122', '1821844127645872129', '流程类型', 'progress_category', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-13 15:51:13', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1823266776280358913', '1823266037671813122', '项目审批', 'Process_sale_project_init', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-13 15:54:09', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1823988104788615170', '1821844127645872129', '任务分类', 'TASK_CATEGORY', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-15 15:40:27', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1825709963586547713', '1821844127645872129', '任务状态', 'TASK_STATE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-20 09:42:30', '1543837863788879870', '2024-08-20 09:45:38', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1825710115005116417', '1825709963586547713', '已同意', 'AGREE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-20 09:43:06', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1825710277563756546', '1825709963586547713', '已拒绝', 'REJECT', 'FRM', 2, NULL, 'NOT_DELETE', '2024-08-20 09:43:45', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1825732094730887169', '1823265797149450242', '已结束', 'end', 'FRM', 2, NULL, 'NOT_DELETE', '2024-08-20 11:10:27', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1825821014902644738', '1823265797149450242', '已取消', 'cancel', 'FRM', 3, NULL, 'NOT_DELETE', '2024-08-20 17:03:47', '1543837863788879870', '2024-08-20 17:03:58', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1825824774081212417', '1821844127645872129', '流程状态标签颜色', 'progress_state_color', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-20 17:18:43', '1543837863788879870', '2024-08-20 17:18:53', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1825824894554206209', '1825824774081212417', 'red', 'cancel', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-20 17:19:12', '1543837863788879870', '2024-08-20 17:21:23', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1825824990905757697', '1825824774081212417', 'green', 'end', 'FRM', 99, NULL, 'NOT_DELETE', '2024-08-20 17:19:35', '1543837863788879870', '2024-08-20 17:21:37', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1825825076305981442', '1825824774081212417', 'blue', 'progress', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-20 17:19:55', '1543837863788879870', '2024-08-20 17:21:30', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826131588752486402', '1823265797149450242', '同意', 'AGREE', 'FRM', 99, NULL, 'NOT_DELETE', '2024-08-21 13:37:53', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826131655349645314', '1823265797149450242', '拒绝', 'REJECT', 'FRM', 99, NULL, 'NOT_DELETE', '2024-08-21 13:38:09', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826132227234607106', '1825824774081212417', '#87d068', 'AGREE', 'FRM', 6, NULL, 'NOT_DELETE', '2024-08-21 13:40:26', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826132360902881282', '1825824774081212417', '#f50', 'REJECT', 'FRM', 99, NULL, 'NOT_DELETE', '2024-08-21 13:40:57', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826583223589089282', '0', '系统结算账户字典', 'SETTLEMENT_ACCOUNT', 'FRM', 6, NULL, 'NOT_DELETE', '2024-08-22 19:32:31', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826583458449141761', '1826583223589089282', '结算分类', 'SETTLEMENT_CATEGORY', 'FRM', 99, NULL, 'NOT_DELETE', '2024-08-22 19:33:27', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826583586488659970', '1826583223589089282', '结算类型', 'SETTLEMENT_TYPE', 'FRM', 2, NULL, 'NOT_DELETE', '2024-08-22 19:33:58', '1543837863788879870', '2024-08-22 19:34:15', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826583803824910337', '1826583586488659970', '收入', 'INCOME', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-22 19:34:50', '1543837863788879870', '2024-08-22 19:35:05', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826584016488706050', '1826583586488659970', '支出', 'EXPEND', 'FRM', 2, NULL, 'NOT_DELETE', '2024-08-22 19:35:40', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826584118875860993', '1834061145421840385', '项目收款', 'PROJECT_PLAY', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-22 19:36:05', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826835700582354946', '1823266037671813122', '项目收款', 'Process_sale_project_play', 'FRM', 2, NULL, 'NOT_DELETE', '2024-08-23 12:15:47', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826880176675807234', '1823988104788615170', '审批', 'Activity_approval', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-23 15:12:31', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1826880337787412482', '1823988104788615170', '财务收款审批', 'Activity_payment_approval', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-23 15:13:09', '1543837863788879870', '2024-08-23 15:14:24', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828238862925099010', '1817123528640118785', 'red', 'UNPAID', 'FRM', 99, NULL, 'NOT_DELETE', '2024-08-27 09:11:27', '1543837863788879870', '2024-08-27 09:13:14', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828239017598447617', '1817123528640118785', '#f50', 'PARTIALLY_PAID', 'FRM', 99, NULL, 'NOT_DELETE', '2024-08-27 09:12:03', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828239167817445378', '1817123528640118785', '#87d068', 'PAID', 'FRM', 99, NULL, 'NOT_DELETE', '2024-08-27 09:12:39', '1543837863788879870', NULL, NULL, '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828713217379418114', '0', '字典显示状态', 'DICT_VIEW_STATE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-28 16:36:22', '1543837863788879870', '2024-08-28 16:49:04', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828713399881973761', '1828713217379418114', '显示', 'VISIBLE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-28 16:37:05', '1543837863788879870', '2024-08-28 16:49:08', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828713486473379842', '1828713217379418114', '不显示', 'NOT_VISIBLE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-28 16:37:26', '1543837863788879870', '2024-08-28 16:49:11', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828713665133953026', '0', '字典编辑状态', 'DICT_EDIT_STATE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-28 16:38:08', '1543837863788879870', '2024-08-28 16:49:18', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828713851042283521', '1828713665133953026', '可新增', 'ADD', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-28 16:38:53', '1543837863788879870', '2024-08-28 16:49:22', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828713927001128961', '1828713665133953026', '不可编辑', 'NOT_EDIT', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-28 16:39:11', '1543837863788879870', '2024-08-28 16:49:26', '1543837863788879870', '', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828972509416296450', '0', '系统物流类型', 'LOGISTICS_CATEGORY', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-29 09:46:42', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828972698386468865', '1828972509416296450', '顺丰快递', 'sf_express', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-29 09:47:27', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828973235894915074', '0', '系统运费支付方式', 'FREIGHT_CATEGORY', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-29 09:49:35', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1828973363225595906', '1828973235894915074', '到付', 'Collect', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-29 09:50:05', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1829400695010660353', '1818181171274067969', '部分发货', 'PART_WAIT_DELIVER', 'FRM', 99, NULL, 'NOT_DELETE', '2024-08-30 14:08:09', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1829439739996278785', '0', '仓库字典', 'WAREHOUSES', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-30 16:43:18', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1829439903733518337', '1829439739996278785', '出入库类型', 'DeliveryRecordCategory', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-30 16:43:57', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1829439994116575233', '1829439903733518337', '入库', 'IN', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-30 16:44:19', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1829440055823175682', '1829439903733518337', '出库', 'OUT', 'FRM', 1, NULL, 'NOT_DELETE', '2024-08-30 16:44:33', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1830493752212803586', '1817123528640118785', 'rgb(245 95 20)', 'PART_WAIT_DELIVER', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-02 14:31:34', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1831138010842181633', '1823266037671813122', '销售出库', 'Process_sale_project_delivery', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-04 09:11:37', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833710088594378753', '1823266037671813122', '采购申请', 'Process_procure', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 11:32:08', '1543837863788879870', '2024-09-11 11:33:42', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833745066602516481', '0', '采购字典', 'PURCHASE_ORDER', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 13:51:08', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833745204712558593', '1833745066602516481', '采购单结算状态', 'SETTLEMENT_STATUS', 'FRM', 99, NULL, 'NOT_DELETE', '2024-09-11 13:51:41', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833745353484521474', '1833745066602516481', '采购单入库状态', 'STORAGE_STATUS', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 13:52:16', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833746046530342914', '1833745353484521474', '未入库', 'NOT_IN_WAREHOUSE', 'FRM', 99, NULL, 'NOT_DELETE', '2024-09-11 13:55:02', '1543837863788879870', '2024-09-11 13:55:34', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833746138716950529', '1833745353484521474', '已入库', 'IN_WAREHOUSE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 13:55:23', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833752158793093122', '1833745204712558593', '已结算', 'COMPLETED', 'FRM', 99, NULL, 'NOT_DELETE', '2024-09-11 14:19:19', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833752262774083585', '1833745204712558593', '未结算', 'NOT_COMPLETED', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 14:19:44', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833782553618079746', '1833745066602516481', '采购入库状态颜色', 'STORAGE_STATUS_COLOR', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 16:20:05', '1543837863788879870', '2024-09-11 16:20:59', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833782955767947266', '1833745066602516481', '采购结算状态颜色', 'SETTLEMENT_STATUS_COLOR', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 16:21:41', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833783988455923713', '1833782553618079746', 'green', 'IN_WAREHOUSE', 'FRM', 99, NULL, 'NOT_DELETE', '2024-09-11 16:25:48', '1543837863788879870', '2024-09-11 16:26:00', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833784130303090689', '1833782553618079746', 'orange', 'NOT_IN_WAREHOUSE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 16:26:21', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833784245864554498', '1833782955767947266', 'orange', 'NOT_COMPLETED', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 16:26:49', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1833784349375782914', '1833782955767947266', 'green', 'COMPLETED', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-11 16:27:14', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1834061145421840385', '1826583458449141761', '收入分类', 'INCOME_CATEGORY', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-12 10:47:07', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1834061300552368129', '1826583458449141761', '支出分类', 'PAY_CATEGORY', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-12 10:47:44', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1834485850045853697', '1834061300552368129', '货物成本', 'GOODS_EXPENDITURE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-13 14:54:44', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1834519835891380226', '1834061300552368129', '客户回扣', 'CUSTOMER_REBATE', 'FRM', 2, NULL, 'NOT_DELETE', '2024-09-13 17:09:47', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1834768299967549441', '1823266037671813122', '报销申请', 'Process_reimbursement', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-14 09:37:06', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1836214439527211010', '1834061300552368129', '福利费用', 'WELFARE_EXPENSES', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-18 09:23:32', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1836279541806817282', '1813112817299574785', '新客户', 'NEW', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-18 13:42:14', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1836686345594396673', '1823266037671813122', '补发流程', 'Process_project_reissue_product', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-19 16:38:43', '1543837863788879870', '2024-09-19 17:26:58', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1836934198338125825', '1818182034587660290', '补货', 'REISSUE_ORDER', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-20 09:03:36', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838140276977745922', '1816785552869478402', '销售项目付款方式', 'payerCategory', 'FRM', 0, NULL, 'NOT_DELETE', '2024-09-23 16:56:08', '1543837863788879870', '2024-09-23 17:04:05', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838141277226975233', '1838140276977745922', '款到发货', 'DeliveryUponPayment', 'FRM', 99, NULL, 'NOT_DELETE', '2024-09-23 17:00:06', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838141446177734658', '1838140276977745922', '货到付款', 'CashOnDelivery', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-23 17:00:46', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838141975133995009', '1838140276977745922', '分期付款', 'hirePurchase', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-23 17:02:53', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838765688611168257', '0', '开票信息分类', 'InvoicingCategory', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 10:21:17', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838766230716571649', '1838765688611168257', '专票', 'SpecialTicket', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 10:23:27', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838766329714728962', '1838765688611168257', '普票', 'GeneralTicket', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 10:23:50', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838871832700682242', '0', '开票信息状态', 'INVOICING_STATE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 17:23:04', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838872028310437889', '1838871832700682242', '已开', 'INVOICING_STATE_COMPLETE', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 17:23:51', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1838872189031972865', '1838871832700682242', '待开', 'INVOICING_STATE_WAIT', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-25 17:24:29', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1839191066567897089', '1834061145421840385', '利息收入', 'INTEREST_INCOME', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-26 14:31:35', '1543837863788879870', '2024-09-26 14:32:02', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1839194086470897665', '1823266037671813122', '收入流程', 'Process_payment', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-26 14:43:35', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1840310339394699266', '1823266037671813122', '采购入库', 'Process_procure_in_warehouse', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-29 16:39:11', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1840313998736183298', '1823988104788615170', '采购审批', 'Activity_procure_approval', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-29 16:53:43', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1840616261069357057', '1814632267572080642', '产品规格分类', 'PRODUCT_SPECS', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-30 12:54:48', '1543837863788879870', '2024-09-30 13:03:59', '1543837863788879870', '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1840616421841223682', '1840616261069357057', '套', 'cover', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-30 12:55:27', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1840616597775499266', '1840616261069357057', '件', 'piece', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-30 12:56:09', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');
INSERT INTO `dev_dict` VALUES ('1840616689584619522', '1840616261069357057', '个', 'individual', 'FRM', 1, NULL, 'NOT_DELETE', '2024-09-30 12:56:30', '1543837863788879870', NULL, NULL, '0', 'NOT_VISIBLE', 'NOT_EDIT');

-- ----------------------------
-- Table structure for dev_email
-- ----------------------------
DROP TABLE IF EXISTS `dev_email`;
CREATE TABLE `dev_email`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `ENGINE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮件引擎',
  `SEND_ACCOUNT` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发件人邮箱',
  `SEND_USER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '发件人昵称',
  `RECEIVE_ACCOUNTS` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '接收人',
  `SUBJECT` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '邮件主题',
  `CONTENT` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '邮件正文',
  `TAG_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标签名',
  `TEMPLATE_NAME` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '模板名',
  `TEMPLATE_PARAM` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '发送参数',
  `RECEIPT_INFO` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '回执信息',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '邮件' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of dev_email
-- ----------------------------

-- ----------------------------
-- Table structure for dev_file
-- ----------------------------
DROP TABLE IF EXISTS `dev_file`;
CREATE TABLE `dev_file`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `ENGINE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '存储引擎',
  `BUCKET` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '存储桶',
  `NAME` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '文件名称',
  `SUFFIX` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文件后缀',
  `SIZE_KB` bigint(20) NULL DEFAULT NULL COMMENT '文件大小kb',
  `SIZE_INFO` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文件大小（格式化后）',
  `OBJ_NAME` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '文件的对象名（唯一名称）',
  `STORAGE_PATH` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '文件存储路径',
  `DOWNLOAD_PATH` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '文件下载路径',
  `THUMBNAIL` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '图片缩略图',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户ID',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '文件' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of dev_file
-- ----------------------------

-- ----------------------------
-- Table structure for dev_job
-- ----------------------------
DROP TABLE IF EXISTS `dev_job`;
CREATE TABLE `dev_job`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `CODE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `ACTION_CLASS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务类名',
  `CRON_EXPRESSION` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT 'cron表达式',
  `JOB_STATUS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '任务状态',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '定时任务' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of dev_job
-- ----------------------------
INSERT INTO `dev_job` VALUES ('1555471535453827073', '定时任务', 'qi06nah38m', 'FRM', 'vip.xiaonuo.dev.modular.job.task.DevJobTimerTaskRunner', '0 0 0 1 * ?', 'STOPPED', 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for dev_log
-- ----------------------------
DROP TABLE IF EXISTS `dev_log`;
CREATE TABLE `dev_log`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '日志分类',
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '日志名称',
  `EXE_STATUS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '执行状态',
  `EXE_MESSAGE` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '具体消息',
  `OP_IP` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作ip',
  `OP_ADDRESS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作地址',
  `OP_BROWSER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作浏览器',
  `OP_OS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作系统',
  `CLASS_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类名称',
  `METHOD_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '方法名称',
  `REQ_METHOD` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '请求方式',
  `REQ_URL` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '请求地址',
  `PARAM_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '请求参数',
  `RESULT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '返回结果',
  `OP_TIME` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `OP_USER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '操作人姓名',
  `SIGN_DATA` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '签名数据',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '日志' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of dev_log
-- ----------------------------

-- ----------------------------
-- Table structure for dev_message
-- ----------------------------
DROP TABLE IF EXISTS `dev_message`;
CREATE TABLE `dev_message`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `SUBJECT` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '主题',
  `CONTENT` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '正文',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '站内信' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of dev_message
-- ----------------------------

-- ----------------------------
-- Table structure for dev_relation
-- ----------------------------
DROP TABLE IF EXISTS `dev_relation`;
CREATE TABLE `dev_relation`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `OBJECT_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象ID',
  `TARGET_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '目标ID',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '关系' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of dev_relation
-- ----------------------------

-- ----------------------------
-- Table structure for dev_sms
-- ----------------------------
DROP TABLE IF EXISTS `dev_sms`;
CREATE TABLE `dev_sms`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `ENGINE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '短信引擎',
  `PHONE_NUMBERS` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '手机号',
  `SIGN_NAME` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '短信签名',
  `TEMPLATE_CODE` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '模板编码',
  `TEMPLATE_PARAM` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '发送参数',
  `RECEIPT_INFO` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '回执信息',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '短信' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of dev_sms
-- ----------------------------

-- ----------------------------
-- Table structure for gen_basic
-- ----------------------------
DROP TABLE IF EXISTS `gen_basic`;
CREATE TABLE `gen_basic`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `DB_TABLE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '主表',
  `DB_TABLE_KEY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '主表主键',
  `PLUGIN_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '插件名',
  `MODULE_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模块名',
  `TABLE_PREFIX` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '移除表前缀',
  `GENERATE_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '生成方式',
  `MODULE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '所属模块',
  `MENU_PID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上级目录',
  `MOBILE_MODULE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '移动端所属模块',
  `FUNCTION_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '功能名',
  `BUS_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务名',
  `CLASS_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类名',
  `FORM_LAYOUT` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '表单布局',
  `GRID_WHETHER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '使用栅格',
  `PACKAGE_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '包名',
  `AUTHOR_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '作者',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '生成基础' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_basic
-- ----------------------------
INSERT INTO `gen_basic` VALUES ('1809769215206965250', 'tenants', 'TENANT_ID', 'snowy-plugin-biz', 'biz', 'Y', 'ZIP', '1809441243660816385', '0', NULL, '租户表', 'tenant', 'Tenants', 'vertical', 'Y', 'vip.xiaonuo', '李治磊', 99, 'NOT_DELETE', '2024-07-07 09:59:39', '1543837863788879870', NULL, NULL);

-- ----------------------------
-- Table structure for gen_config
-- ----------------------------
DROP TABLE IF EXISTS `gen_config`;
CREATE TABLE `gen_config`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `BASIC_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '基础ID',
  `IS_TABLE_KEY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否主键',
  `FIELD_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '字段',
  `FIELD_REMARK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `FIELD_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '类型',
  `FIELD_JAVA_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '实体类型',
  `EFFECT_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '作用类型',
  `DICT_TYPE_CODE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '字典',
  `WHETHER_TABLE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列表显示',
  `WHETHER_RETRACT` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '列省略',
  `WHETHER_ADD_UPDATE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否增改',
  `WHETHER_REQUIRED` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '必填',
  `QUERY_WHETHER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '查询',
  `QUERY_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '查询方式',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序',
  `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '生成配置' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_config
-- ----------------------------

-- ----------------------------
-- Table structure for inventory
-- ----------------------------
DROP TABLE IF EXISTS `inventory`;
CREATE TABLE `inventory`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `WAREHOUSES_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '仓库id',
  `PRODUCT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '产品Id',
  `CURRENT_COUNT` decimal(15, 0) NOT NULL DEFAULT 0 COMMENT '当前库存',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
  PRIMARY KEY (`ID`) USING BTREE,
  UNIQUE INDEX `idx_product_warehouse`(`PRODUCT_ID`, `WAREHOUSES_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '仓库库存' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of inventory
-- ----------------------------

-- ----------------------------
-- Table structure for mobile_resource
-- ----------------------------
DROP TABLE IF EXISTS `mobile_resource`;
CREATE TABLE `mobile_resource`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '主键',
  `PARENT_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '父ID',
  `TITLE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `CODE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `MODULE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模块',
  `MENU_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单类型',
  `PATH` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '路径',
  `ICON` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图标',
  `COLOR` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '颜色',
  `REG_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '规则类型',
  `STATUS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '可用状态',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '移动资源' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of mobile_resource
-- ----------------------------
INSERT INTO `mobile_resource` VALUES ('1623380023993298945', NULL, '业务', '217gcp9ifi', 'MODULE', NULL, NULL, NULL, 'container-outlined', '#1890ff', NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623380258656219138', '0', '机构管理', NULL, 'MENU', '1623380023993298945', 'MENU', '/pages/biz/org/index', 'apartment-outlined', '#1890ff', 'YES', 'ENABLE', 0, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623380614295449601', '0', '岗位管理', NULL, 'MENU', '1623380023993298945', 'MENU', '/pages/biz/position/index', 'robot-outlined', '#9c28b1', 'YES', 'ENABLE', 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623380765202313218', '0', '人员管理', NULL, 'MENU', '1623380023993298945', 'MENU', '/pages/biz/user/index', 'team-outlined', '#fed835', 'YES', 'ENABLE', 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623381127095250946', '0', '更多', NULL, 'MENU', '1623380023993298945', 'CATALOG', '7029146815941316608', 'small-dash-outlined', '#f1627e', 'YES', 'ENABLE', 7, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623381298801668098', '1623380258656219138', '新增机构', 'mobileBizOrgAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623381632131395586', '1623380258656219138', '编辑机构', 'mobileBizOrgEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623381698837606401', '1623380258656219138', '删除机构', 'mobileBizOrgDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623696035909316610', '1623380614295449601', '新增岗位', 'mobileBizPositionAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623696094872842242', '1623380614295449601', '编辑岗位', 'mobileBizPositionEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623696153760870401', '1623380614295449601', '删除岗位', 'mobileBizPositionDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623696236267024386', '1623380765202313218', '新增人员', 'mobileBizUserAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623696292042878977', '1623380765202313218', '编辑人员', 'mobileBizUserEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `mobile_resource` VALUES ('1623696346547859458', '1623380765202313218', '删除人员', 'mobileBizUserDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');

-- ----------------------------
-- Table structure for product_relation
-- ----------------------------
DROP TABLE IF EXISTS `product_relation`;
CREATE TABLE `product_relation`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `OBJECT_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象ID',
  `TARGET_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '目标ID',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '产品关系' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of product_relation
-- ----------------------------

-- ----------------------------
-- Table structure for sale_project_follow_up
-- ----------------------------
DROP TABLE IF EXISTS `sale_project_follow_up`;
CREATE TABLE `sale_project_follow_up`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `PROJECT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '跟进项目编号',
  `FOLLOW_UP_TIME` datetime NOT NULL COMMENT '跟进时间',
  `CATEGORY` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '跟进类型',
  `CONTENT` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '内容',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息 存放附件',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '销售项目跟踪记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sale_project_follow_up
-- ----------------------------

-- ----------------------------
-- Table structure for settlement_account_statement
-- ----------------------------
DROP TABLE IF EXISTS `settlement_account_statement`;
CREATE TABLE `settlement_account_statement`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `ACCOUNT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '账户编号',
  `PROCESS_ID` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '操作编号，存储关联的流水编号',
  `AFTER_AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '变更后金额',
  `BEFORE_AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '当前金额',
  `AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '变更金额',
  `SETTLEMENT_TYPE` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '收支分类',
  `SETTLEMENT_CATEGORY` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '结算类型',
  `PROCESS_CATEGORY` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '流程类型',
  `PAYER_TIME` datetime NULL DEFAULT NULL COMMENT '支付转账日期',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '账户流水表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of settlement_account_statement
-- ----------------------------

-- ----------------------------
-- Table structure for supplier
-- ----------------------------
DROP TABLE IF EXISTS `supplier`;
CREATE TABLE `supplier`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '供应商名称',
  `CONTACTS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系人',
  `PHONE` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `BANK_NAME` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '开户行',
  `BANK_ACCOUNT` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '银行账户',
  `STATUS` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '供应商状态',
  `ENTERPRISE_NATURE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '企业性质',
  `TAX_REGISTRATION_NUMBER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '税务登记号',
  `PAYMENT_METHOD` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '结算方式',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序编码',
  `DELETE_FLAG` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '供应商' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of supplier
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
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
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------

-- ----------------------------
-- Table structure for sys_org
-- ----------------------------
DROP TABLE IF EXISTS `sys_org`;
CREATE TABLE `sys_org`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `PARENT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '父id',
  `DIRECTOR_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '主管ID',
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `CODE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '组织' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_org
-- ----------------------------
INSERT INTO `sys_org` VALUES ('1543842934270394368', '0', NULL, '福地科技有限公司', 'yfqtrbd5qz', 'COMPANY', 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_org` VALUES ('1543842934270394370', '1543842934270394368', '1543837863788879880', '工会办公室', '5ruzr6n7g7', 'DEPT', 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_org` VALUES ('1543842934270394371', '1543842934270394368', '1543837863788879883', '综合管理部', 'l4sdfnw27p', 'DEPT', 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_org` VALUES ('1543842934270394372', '1543842934270394368', '1543837863788879887', '财务资产部', 'h7yq9t1q0t', 'DEPT', 5, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_org` VALUES ('1543842934270394373', '1543842934270394368', '1543837863788879892', '人力资源部', '245ryxcbqh', 'DEPT', 6, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_org` VALUES ('1543842934270394374', '1543842934270394368', '1543837863788879898', '党群工作部', 'sc6jkffc4d', 'DEPT', 7, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_org` VALUES ('1543842934270394375', '1543842934270394368', '1543837863788879903', '纪检监督部', '39t022fx1m', 'DEPT', 8, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_org` VALUES ('1543842934270394376', '1543842934270394368', '1543837863788879907', '生产技术部', '34m3lam984', 'DEPT', 9, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_org` VALUES ('1543842934270394377', '1543842934270394368', '1543837863788879912', '计划营销部', 'w742mipwer', 'DEPT', 10, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_org` VALUES ('1543842934270394378', '1543842934270394368', '1543837863788879917', '后勤保卫部', 'b71pvf46do', 'DEPT', 11, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');

-- ----------------------------
-- Table structure for sys_position
-- ----------------------------
DROP TABLE IF EXISTS `sys_position`;
CREATE TABLE `sys_position`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `ORG_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '组织id',
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `CODE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '职位' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_position
-- ----------------------------
INSERT INTO `sys_position` VALUES ('1543899639134019583', '1543842934270394368', '董事长', 'rsz5dmh762', 'HIGH', 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_position` VALUES ('1543899639134019584', '1543842934270394368', '总经理', 'wo1araqs2z', 'HIGH', 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_position` VALUES ('1543899639134019585', '1543842934270394368', '副总经理', 'asqvwbsc16', 'HIGH', 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_position` VALUES ('1543899639134019587', '1543842934270394368', '总经理助理', 'aln9y4tno6', 'HIGH', 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_position` VALUES ('1543899639134019591', '1543842934270394368', '部门经理', 'krq0kj7oio', 'MIDDLE', 5, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');

-- ----------------------------
-- Table structure for sys_relation
-- ----------------------------
DROP TABLE IF EXISTS `sys_relation`;
CREATE TABLE `sys_relation`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `OBJECT_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '对象ID',
  `TARGET_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '目标ID',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '关系' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_relation
-- ----------------------------
INSERT INTO `sys_relation` VALUES ('1571134629653872641', '1543837863788879872', NULL, 'SYS_USER_WORKBENCH_DATA', '{\"shortcut\":[{\"id\":\"1548901111999772426\",\"title\":\"系统配置\",\"icon\":\"appstore-outlined\",\"path\":\"/sys/config\"}]}');
INSERT INTO `sys_relation` VALUES ('1635249219594788866', '1570687866138206208', '1623380258656219138', 'SYS_ROLE_HAS_MOBILE_MENU', '{\"menuId\":\"1623380258656219138\",\"buttonInfo\":[\"1623381298801668098\",\"1623381632131395586\",\"1623381698837606401\"]}');
INSERT INTO `sys_relation` VALUES ('1635249219594788867', '1570687866138206208', '1623380614295449601', 'SYS_ROLE_HAS_MOBILE_MENU', '{\"menuId\":\"1623380614295449601\",\"buttonInfo\":[\"1623696035909316610\",\"1623696094872842242\",\"1623696153760870401\"]}');
INSERT INTO `sys_relation` VALUES ('1635249219594788868', '1570687866138206208', '1623380765202313218', 'SYS_ROLE_HAS_MOBILE_MENU', '{\"menuId\":\"1623380765202313218\",\"buttonInfo\":[\"1623696236267024386\",\"1623696292042878977\",\"1623696346547859458\"]}');
INSERT INTO `sys_relation` VALUES ('1635249219594788869', '1570687866138206208', '1623381127095250946', 'SYS_ROLE_HAS_MOBILE_MENU', '{\"menuId\":\"1623381127095250946\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1635249448540872706', '1570687866138206209', '1623380258656219138', 'SYS_ROLE_HAS_MOBILE_MENU', '{\"menuId\":\"1623380258656219138\",\"buttonInfo\":[\"1623381298801668098\",\"1623381632131395586\",\"1623381698837606401\"]}');
INSERT INTO `sys_relation` VALUES ('1635249448540872707', '1570687866138206209', '1623380614295449601', 'SYS_ROLE_HAS_MOBILE_MENU', '{\"menuId\":\"1623380614295449601\",\"buttonInfo\":[\"1623696035909316610\",\"1623696094872842242\",\"1623696153760870401\"]}');
INSERT INTO `sys_relation` VALUES ('1635249448540872708', '1570687866138206209', '1623380765202313218', 'SYS_ROLE_HAS_MOBILE_MENU', '{\"menuId\":\"1623380765202313218\",\"buttonInfo\":[\"1623696236267024386\",\"1623696292042878977\",\"1623696346547859458\"]}');
INSERT INTO `sys_relation` VALUES ('1635249448540872709', '1570687866138206209', '1623381127095250946', 'SYS_ROLE_HAS_MOBILE_MENU', '{\"menuId\":\"1623381127095250946\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862286688257', '1570687866138206208', '/biz/dict/edit', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/dict/edit\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882562', '1570687866138206208', '/biz/dict/page', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/dict/page\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882563', '1570687866138206208', '/biz/dict/tree', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/dict/tree\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882564', '1570687866138206208', '/biz/org/add', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/add\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882565', '1570687866138206208', '/biz/org/delete', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/delete\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882566', '1570687866138206208', '/biz/org/detail', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/detail\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882567', '1570687866138206208', '/biz/org/edit', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/edit\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882568', '1570687866138206208', '/biz/org/orgTreeSelector', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/orgTreeSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882569', '1570687866138206208', '/biz/org/page', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/page\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882570', '1570687866138206208', '/biz/org/tree', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/tree\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862290882571', '1570687866138206208', '/biz/org/userSelector', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/userSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862299271169', '1570687866138206208', '/biz/position/add', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/add\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862299271170', '1570687866138206208', '/biz/position/delete', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/delete\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862299271171', '1570687866138206208', '/biz/position/detail', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/detail\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862299271172', '1570687866138206208', '/biz/position/edit', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/edit\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862299271173', '1570687866138206208', '/biz/position/orgTreeSelector', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/orgTreeSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862299271174', '1570687866138206208', '/biz/position/page', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/page\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465474', '1570687866138206208', '/biz/position/positionSelector', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/positionSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465475', '1570687866138206208', '/biz/user/add', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/add\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465476', '1570687866138206208', '/biz/user/delete', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/delete\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465477', '1570687866138206208', '/biz/user/detail', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/detail\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465478', '1570687866138206208', '/biz/user/disableUser', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/disableUser\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465479', '1570687866138206208', '/biz/user/edit', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/edit\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465480', '1570687866138206208', '/biz/user/enableUser', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/enableUser\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465481', '1570687866138206208', '/biz/user/export', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/export\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465482', '1570687866138206208', '/biz/user/exportUserInfo', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/exportUserInfo\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465483', '1570687866138206208', '/biz/user/grantRole', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/grantRole\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465484', '1570687866138206208', '/biz/user/orgListSelector', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/orgListSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862303465485', '1570687866138206208', '/biz/user/orgTreeSelector', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/orgTreeSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862311854081', '1570687866138206208', '/biz/user/ownRole', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/ownRole\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862311854082', '1570687866138206208', '/biz/user/page', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/page\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862311854083', '1570687866138206208', '/biz/user/positionSelector', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/positionSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862311854084', '1570687866138206208', '/biz/user/resetPassword', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/resetPassword\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862311854085', '1570687866138206208', '/biz/user/roleSelector', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/roleSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1689960862311854086', '1570687866138206208', '/biz/user/userSelector', 'SYS_ROLE_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/userSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809495534211780610', '1543837863788879873', '1570687866138206209', 'SYS_USER_HAS_ROLE', NULL);
INSERT INTO `sys_relation` VALUES ('1809495562460418050', '1543837863788879871', '1570687866138206208', 'SYS_USER_HAS_ROLE', NULL);
INSERT INTO `sys_relation` VALUES ('1809557317282758657', '1570687866138206208', '1548901111999770526', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999770526\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809557317349867521', '1570687866138206208', '1548901111999770826', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999770826\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809557317349867522', '1570687866138206208', '1548901111999770926', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999770926\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809557317349867523', '1570687866138206208', '1548901111999771026', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999771026\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809557317349867524', '1570687866138206208', '1548901111999771226', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999771226\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809557317349867525', '1570687866138206208', '1548901111999772026', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999772026\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809557317349867526', '1570687866138206208', '1689891405367353346', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1689891405367353346\",\"buttonInfo\":[\"1689892202679377921\"]}');
INSERT INTO `sys_relation` VALUES ('1809557317349867527', '1570687866138206208', '1548901111999773978', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773978\",\"buttonInfo\":[\"1571129529564758017\",\"1571129929961406466\",\"1571130756155408386\",\"1571130811058847745\"]}');
INSERT INTO `sys_relation` VALUES ('1809557317349867528', '1570687866138206208', '1548901111999773979', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773979\",\"buttonInfo\":[\"1571130973294526465\",\"1571131043532341249\",\"1571131137006600193\",\"1571131427361488898\",\"1571131544973967361\",\"1571131727656878081\",\"1571132076853657601\",\"1635110416263262209\",\"1635110536451043329\"]}');
INSERT INTO `sys_relation` VALUES ('1809557317349867529', '1570687866138206208', '1548901111999773980', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773980\",\"buttonInfo\":[\"1571132393993371649\",\"1571132468178026497\",\"1571132576143605761\",\"1571132658851086338\"]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173889', '1543837863788879873', '/biz/dict/edit', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/dict/edit\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173890', '1543837863788879873', '/biz/dict/page', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/dict/page\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173891', '1543837863788879873', '/biz/dict/tree', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/dict/tree\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173892', '1543837863788879873', '/biz/org/add', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/add\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173893', '1543837863788879873', '/biz/org/delete', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/delete\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173894', '1543837863788879873', '/biz/org/detail', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/detail\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173895', '1543837863788879873', '/biz/org/edit', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/edit\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173896', '1543837863788879873', '/biz/org/orgTreeSelector', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/orgTreeSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173897', '1543837863788879873', '/biz/org/page', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/page\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173898', '1543837863788879873', '/biz/org/tree', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/tree\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173899', '1543837863788879873', '/biz/org/userSelector', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/org/userSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173900', '1543837863788879873', '/biz/position/add', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/add\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173901', '1543837863788879873', '/biz/position/delete', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/delete\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173902', '1543837863788879873', '/biz/position/detail', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/detail\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173903', '1543837863788879873', '/biz/position/edit', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/edit\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173904', '1543837863788879873', '/biz/position/orgTreeSelector', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/orgTreeSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173905', '1543837863788879873', '/biz/position/page', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/page\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173906', '1543837863788879873', '/biz/position/positionSelector', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/position/positionSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173907', '1543837863788879873', '/biz/tenants/add', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/tenants/add\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173908', '1543837863788879873', '/biz/tenants/delete', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/tenants/delete\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173909', '1543837863788879873', '/biz/tenants/detail', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/tenants/detail\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173910', '1543837863788879873', '/biz/tenants/edit', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/tenants/edit\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173911', '1543837863788879873', '/biz/tenants/page', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/tenants/page\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173912', '1543837863788879873', '/biz/user/add', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/add\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173913', '1543837863788879873', '/biz/user/delete', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/delete\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173914', '1543837863788879873', '/biz/user/detail', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/detail\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173915', '1543837863788879873', '/biz/user/disableUser', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/disableUser\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173916', '1543837863788879873', '/biz/user/edit', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/edit\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173917', '1543837863788879873', '/biz/user/enableUser', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/enableUser\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173918', '1543837863788879873', '/biz/user/export', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/export\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173919', '1543837863788879873', '/biz/user/exportUserInfo', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/exportUserInfo\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173920', '1543837863788879873', '/biz/user/grantRole', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/grantRole\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173921', '1543837863788879873', '/biz/user/orgListSelector', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/orgListSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173922', '1543837863788879873', '/biz/user/orgTreeSelector', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/orgTreeSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173923', '1543837863788879873', '/biz/user/ownRole', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/ownRole\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173924', '1543837863788879873', '/biz/user/page', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/page\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173925', '1543837863788879873', '/biz/user/positionSelector', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/positionSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173926', '1543837863788879873', '/biz/user/resetPassword', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/resetPassword\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173927', '1543837863788879873', '/biz/user/roleSelector', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/roleSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558301195173928', '1543837863788879873', '/biz/user/userSelector', 'SYS_USER_HAS_PERMISSION', '{\"apiUrl\":\"/biz/user/userSelector\",\"scopeCategory\":\"SCOPE_ALL\",\"scopeDefineOrgIdList\":[]}');
INSERT INTO `sys_relation` VALUES ('1809558970752892929', '1543837863788879873', NULL, 'SYS_USER_WORKBENCH_DATA', '{\"shortcut\":[{\"id\":\"1548901111999773978\",\"title\":\"机构管理\",\"icon\":\"cluster-outlined\",\"path\":\"/biz/org\"},{\"id\":\"1548901111999773979\",\"title\":\"人员管理\",\"icon\":\"user-outlined\",\"path\":\"/biz/user\"},{\"id\":\"1548901111999773980\",\"title\":\"岗位管理\",\"icon\":\"apartment-outlined\",\"path\":\"/biz/position\"}]}');
INSERT INTO `sys_relation` VALUES ('1809559195575975937', '1543837863788879871', NULL, 'SYS_USER_WORKBENCH_DATA', '{\"shortcut\":[{\"id\":\"1548901111999770526\",\"title\":\"系统首页\",\"icon\":\"home-outlined\",\"path\":\"/index\"},{\"id\":\"1548901111999771226\",\"title\":\"角色授权\",\"icon\":\"deployment-unit-outlined\",\"path\":\"/sys/role\"}]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924801', '1809445918292316161', '1808377557019672577', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1808377557019672577\",\"buttonInfo\":[\"1808377557019672578\",\"1808377557019672579\",\"1808377557019672580\",\"1808377557019672581\"]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924802', '1809445918292316161', '1548901111999771326', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999771326\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924803', '1809445918292316161', '1548901111999771426', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999771426\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924804', '1809445918292316161', '1809564658388500482', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1809564658388500482\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924805', '1809445918292316161', '1548901111999771726', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999771726\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924806', '1809445918292316161', '1548901111999771826', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999771826\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924807', '1809445918292316161', '1548901111999771926', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999771926\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924808', '1809445918292316161', '1548901111999772226', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999772226\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924809', '1809445918292316161', '1548901111999772326', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999772326\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924810', '1809445918292316161', '1548901111999772426', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999772426\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924811', '1809445918292316161', '1548901111999772526', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999772526\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924812', '1809445918292316161', '1548901111999772626', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999772626\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924813', '1809445918292316161', '1548901111999772726', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999772726\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924814', '1809445918292316161', '1548901111999772826', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999772826\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924815', '1809445918292316161', '1548901111999772926', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999772926\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924816', '1809445918292316161', '1548901111999773226', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773226\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924817', '1809445918292316161', '1548901111999773326', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773326\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924818', '1809445918292316161', '1548901111999773254', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773254\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924819', '1809445918292316161', '1548901111999773427', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773427\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924820', '1809445918292316161', '1548901111999773428', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773428\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924821', '1809445918292316161', '1548901111999773429', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773429\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924822', '1809445918292316161', '1548901111999773430', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773430\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924823', '1809445918292316161', '1548901111999773431', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773431\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924824', '1809445918292316161', '1548901111999773432', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773432\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924825', '1809445918292316161', '1548901111999773433', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773433\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924826', '1809445918292316161', '1548901111999773434', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773434\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924827', '1809445918292316161', '1548901111999773435', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773435\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924828', '1809445918292316161', '1548901111999773436', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773436\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924829', '1809445918292316161', '1548901111999773437', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773437\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924830', '1809445918292316161', '1548901111999773438', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773438\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924831', '1809445918292316161', '1548901111999773439', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773439\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924832', '1809445918292316161', '1548901111999773440', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773440\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924833', '1809445918292316161', '1548901111999773441', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773441\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924834', '1809445918292316161', '1548901111999773442', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773442\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924835', '1809445918292316161', '1548901111999773443', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773443\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924836', '1809445918292316161', '1548901111999773444', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773444\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924837', '1809445918292316161', '1548901111999773445', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773445\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924838', '1809445918292316161', '1689894316554067969', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1689894316554067969\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924839', '1809445918292316161', '1689894577238450177', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1689894577238450177\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924840', '1809445918292316161', '1623378675591671810', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1623378675591671810\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809575158878924841', '1809445918292316161', '1623378996099411969', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1623378996099411969\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809580601990803458', '1543837863788879870', '1809445918292316161', 'SYS_USER_HAS_ROLE', NULL);
INSERT INTO `sys_relation` VALUES ('1809768097932460033', '1570687866138206209', '1548901111999770526', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999770526\",\"buttonInfo\":[]}');
INSERT INTO `sys_relation` VALUES ('1809768097932460034', '1570687866138206209', '1689891405367353346', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1689891405367353346\",\"buttonInfo\":[\"1689892202679377921\"]}');
INSERT INTO `sys_relation` VALUES ('1809768097932460035', '1570687866138206209', '1548901111999773978', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773978\",\"buttonInfo\":[\"1571129529564758017\",\"1571129929961406466\",\"1571130756155408386\",\"1571130811058847745\"]}');
INSERT INTO `sys_relation` VALUES ('1809768097932460036', '1570687866138206209', '1548901111999773979', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773979\",\"buttonInfo\":[\"1571130973294526465\",\"1571131043532341249\",\"1571131137006600193\",\"1571131427361488898\",\"1571131544973967361\",\"1571131727656878081\",\"1571132076853657601\",\"1635110416263262209\",\"1635110536451043329\"]}');
INSERT INTO `sys_relation` VALUES ('1809768097932460037', '1570687866138206209', '1548901111999773980', 'SYS_ROLE_HAS_RESOURCE', '{\"menuId\":\"1548901111999773980\",\"buttonInfo\":[\"1571132393993371649\",\"1571132468178026497\",\"1571132576143605761\",\"1571132658851086338\"]}');

-- ----------------------------
-- Table structure for sys_resource
-- ----------------------------
DROP TABLE IF EXISTS `sys_resource`;
CREATE TABLE `sys_resource`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `PARENT_ID` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '父id',
  `TITLE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '别名',
  `CODE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `MODULE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '模块',
  `MENU_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '菜单类型',
  `PATH` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '路径',
  `COMPONENT` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '组件',
  `ICON` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '图标',
  `COLOR` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '颜色',
  `VISIBLE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '是否可见',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '资源' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_resource
-- ----------------------------
INSERT INTO `sys_resource` VALUES ('1548901111999770525', NULL, '系统', NULL, 'system', 'MODULE', '', NULL, NULL, NULL, 'appstore-add-outlined', '#05a045', NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1548901111999770526', '0', '系统首页', 'index', 'system', 'MENU', '1548901111999773976', 'MENU', '/index', 'index/index', 'home-outlined', NULL, 'TRUE', 2, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-07 09:53:08', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1548901111999770726', '0', '组织架构', NULL, 'wxq116zcyp', 'MENU', '1548901111999770525', 'CATALOG', '/e4y8y7ib2p', NULL, 'apartment-outlined', NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1548901111999770826', '1548901111999770726', '组织管理', 'sysOrg', '7scuix7595', 'MENU', '1548901111999770525', 'MENU', '/sys/org', 'sys/org/index', 'cluster-outlined', NULL, NULL, 5, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1548901111999770926', '1548901111999770726', '用户管理', 'sysUser', 'ue0wd497yb', 'MENU', '1548901111999770525', 'MENU', '/sys/user', 'sys/user/index', 'user-outlined', NULL, NULL, 6, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1548901111999771026', '1548901111999770726', '职位管理', 'sysPosition', 'fkbckffqxi', 'MENU', '1548901111999770525', 'MENU', '/sys/position', 'sys/position/index', 'apartment-outlined', NULL, NULL, 7, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1548901111999771126', '0', '权限管控', NULL, 'k7av3f3rg6', 'MENU', '1809441243660816385', 'CATALOG', '/5k9uuuzafi', NULL, 'user-switch-outlined', NULL, NULL, 8, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999771226', '1809445352191299585', '角色授权', 'sysRole', 'hwjxhcg122', 'MENU', '1548901111999770525', 'MENU', '/sys/role', 'sys/role/index', 'deployment-unit-outlined', NULL, 'TRUE', 9, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 12:32:56', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999771326', '1548901111999771126', '模块管理', 'sysModule', 'opli26z18q', 'MENU', '1809441243660816385', 'MENU', '/sys/module', 'sys/resource/module/index', 'appstore-add-outlined', NULL, NULL, 10, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999771426', '1548901111999771126', '菜单管理', 'sysMenu', 'q38j3bb839', 'MENU', '1809441243660816385', 'MENU', '/sys/menu', 'sys/resource/menu/index', 'pic-left-outlined', NULL, NULL, 11, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999771626', '0', '基础工具', NULL, 'nplvu771br', 'MENU', '1809441243660816385', 'CATALOG', '/ozmlc6eyw5', NULL, 'tool-outlined', NULL, NULL, 13, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 19:55:44', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1548901111999771726', '1809555867404140545', '文件管理', 'devFile', 'n25k83x4sy', 'MENU', '1548901111999770525', 'MENU', '/dev/file/index', 'dev/file/index', 'copy-outlined', NULL, 'TRUE', 14, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-24 16:25:07', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1548901111999771826', '1548901111999771626', '邮件推送', 'devEmail', 'x4fx2a91tq', 'MENU', '1809441243660816385', 'MENU', '/dev/email/index', 'dev/email/index', 'send-outlined', NULL, NULL, 15, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 19:55:44', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1548901111999771926', '1548901111999771626', '短信发送', 'devSms', 'nnjsr7tkrs', 'MENU', '1809441243660816385', 'MENU', '/dev/sms/index', 'dev/sms/index', 'mail-outlined', NULL, 'TRUE', 16, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 19:55:44', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1548901111999772026', '1809555867404140545', '站内信息', 'devMessage', '0yitzu8786', 'MENU', '1548901111999770525', 'MENU', '/dev/message/index', 'dev/message/index', 'message-outlined', NULL, 'TRUE', 17, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 19:55:35', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1548901111999772126', '0', '系统运维', NULL, '3poiqgf7zx', 'MENU', '1809441243660816385', 'CATALOG', '/a0l7fxfq3m', NULL, 'hdd-outlined', NULL, NULL, 18, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999772226', '1548901111999772126', '三方用户', 'authThird', 'xf89fmzrtz', 'MENU', '1809441243660816385', 'MENU', '/auth/third', 'auth/third/index', 'team-outlined', NULL, NULL, 19, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999772326', '1548901111999772126', '数据字典', 'devDict', 'pzr1auhqf3', 'MENU', '1809441243660816385', 'MENU', '/sys/dict', 'dev/dict/index', 'file-search-outlined', NULL, NULL, 20, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999772426', '1548901111999772126', '系统配置', 'devConfig', '38zmn86vxg', 'MENU', '1809441243660816385', 'MENU', '/sys/config', 'dev/config/index', 'setting-outlined', NULL, NULL, 21, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999772526', '1548901111999772126', '任务调度', 'devJob', 'mj2p3y3hzq', 'MENU', '1809441243660816385', 'MENU', '/dev/job', 'dev/job/index', 'field-time-outlined', NULL, NULL, 22, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999772626', '1548901111999772126', '会话管理', 'authMonitor', '4x1fpyaxys', 'MENU', '1809441243660816385', 'MENU', '/auth/monitor', 'auth/monitor/index', 'usergroup-delete-outlined', NULL, NULL, 23, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999772726', '1548901111999772126', '系统监控', 'devMonitor', 'sugg84qph2', 'MENU', '1809441243660816385', 'MENU', '/dev/monitor', 'dev/monitor/index', 'database-outlined', NULL, NULL, 24, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999772826', '1548901111999772126', '连接监控', '连接监控', '1xw98nknao', 'MENU', '1809441243660816385', 'IFRAME', 'http://localhost:82/druid/index.html', NULL, 'console-sql-outlined', NULL, NULL, 25, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999772926', '1548901111999772126', '接口文档', 'jieKouWenDang', 'ookzmx37dt', 'MENU', '1809441243660816385', 'IFRAME', 'http://localhost:82/doc.html', NULL, 'file-word-outlined', NULL, NULL, 26, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773126', '1548901111999772126', '日志审计', NULL, 'i7wpmggo6a', 'MENU', '1809441243660816385', 'CATALOG', '/x1vjuegii4', NULL, 'robot-outlined', NULL, NULL, 27, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773226', '1548901111999773126', '访问日志', 'devVislog', 'gr29jwaigx', 'MENU', '1809441243660816385', 'MENU', '/dev/vislog', 'dev/log/vislog/index', 'bars-outlined', NULL, NULL, 28, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773250', '0', '在线开发', NULL, 'fk5m5c6b3u', 'MENU', '1809441243660816385', 'CATALOG', '/94mcv3octp', NULL, 'project-outlined', NULL, NULL, 41, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773254', '1548901111999773250', '代码生成', 'genIndex', 'ymyd8xlp5i', 'MENU', '1809441243660816385', 'MENU', '/gen', 'gen/index', 'rocket-outlined', NULL, NULL, 45, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773326', '1548901111999773126', '操作日志', 'devOplog', '4jbjjrz8h7', 'MENU', '1809441243660816385', 'MENU', '/dev/oplog', 'dev/log/oplog/index', 'bars-outlined', NULL, NULL, 29, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773426', '0', '开发示例', NULL, 'kyd5idwiwr', 'MENU', '1809441243660816385', 'CATALOG', '/e2re4evf5y', NULL, 'project-outlined', NULL, NULL, 30, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773427', '1548901111999773426', '图标选择', 'tuBiaoXuanZe', '97ygt0hy8t', 'MENU', '1809441243660816385', 'MENU', '/exm/iconSelect', 'exm/iconSelect/index', 'appstore-outlined', NULL, NULL, 31, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773428', '1548901111999773426', 'ECK线图', 'eCKXianTu', '7voetv0mru', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/eCKXianTu', 'exm/chart/eCKXianTu', 'appstore-outlined', NULL, NULL, 32, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773429', '1548901111999773426', 'EC仪表图', 'eCYiBiaoTu', 'c4uor9wg1b', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/eCYiBiaoTu', 'exm/chart/eCYiBiaoTu', 'appstore-outlined', NULL, NULL, 33, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773430', '1548901111999773426', 'EC散点图', 'eCSanDianTu', '6r6ti8izxi', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/eCSanDianTu', 'exm/chart/eCSanDianTu', 'appstore-outlined', NULL, NULL, 34, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773431', '1548901111999773426', 'EC柱状图', 'eCZhuZhuangTu', 's3ft1ri9qz', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/eCZhuZhuangTu', 'exm/chart/eCZhuZhuangTu', 'appstore-outlined', NULL, NULL, 35, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773432', '1548901111999773426', 'EC树形图', 'eCShuXingTu', '63lz6owubp', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/eCShuXingTu', 'exm/chart/eCShuXingTu', 'appstore-outlined', NULL, NULL, 36, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773433', '1548901111999773426', 'EC漏斗图', 'eCLouDouTu', 'd46vov3j2d', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/eCLouDouTu', 'exm/chart/eCLouDouTu', 'appstore-outlined', NULL, NULL, 37, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773434', '1548901111999773426', 'EC线形图', 'eCXianXingTu', 'dgp8hclhlr', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/eCXianXingTu', 'exm/chart/eCXianXingTu', 'appstore-outlined', NULL, NULL, 38, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773435', '1548901111999773426', 'EC饼状图', 'eCBingZhuangTu', '2y1g7u2p1k', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/eCBingZhuangTu', 'exm/chart/eCBingZhuangTu', 'appstore-outlined', NULL, NULL, 39, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773436', '1548901111999773426', 'G2进度图', 'g2JinDuTu', '8vvhyctv2w', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2JinDuTu', 'exm/chart/g2JinDuTu', 'appstore-outlined', NULL, NULL, 40, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773437', '1548901111999773426', 'G2子弹图', 'g2ZiDanTu', '3lgc3ci5f3', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2ZiDanTu', 'exm/chart/g2ZiDanTu', 'appstore-outlined', NULL, NULL, 41, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773438', '1548901111999773426', 'G2散点图', 'g2SanDianTu', 'e22qm4b30d', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2SanDianTu', 'exm/chart/g2SanDianTu', 'appstore-outlined', NULL, NULL, 42, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773439', '1548901111999773426', 'G2柱状图', 'g2ZhuZhuangTu', '92huf33fcf', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2ZhuZhuangTu', 'exm/chart/g2ZhuZhuangTu', 'appstore-outlined', NULL, NULL, 43, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773440', '1548901111999773426', 'G2漏斗图', 'g2LouDouTu', '7w3gnlts80', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2LouDouTu', 'exm/chart/g2LouDouTu', 'appstore-outlined', NULL, NULL, 44, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773441', '1548901111999773426', 'G2折线图', 'g2ZheXianTu', '4g3gr90z1i', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2ZheXianTu', 'exm/chart/g2ZheXianTu', 'appstore-outlined', NULL, NULL, 45, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773442', '1548901111999773426', 'G2词云图', 'g2CiYunTu', 'atpbicf8em', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2CiYunTu', 'exm/chart/g2CiYunTu', 'appstore-outlined', NULL, NULL, 46, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773443', '1548901111999773426', 'G2面积图', 'g2MianJiTu', 'm5lnxo3d56', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2MianJiTu', 'exm/chart/g2MianJiTu', 'appstore-outlined', NULL, NULL, 47, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773444', '1548901111999773426', 'G2饼状图', 'g2BingZhuangTu', 'tmn482a18x', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2BingZhuangTu', 'exm/chart/g2BingZhuangTu', 'appstore-outlined', NULL, NULL, 48, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773445', '1548901111999773426', 'G2条形图', 'g2TiaoXingTu', 'aej0gwpe43', 'MENU', '1809441243660816385', 'MENU', '/exm/chart/g2TiaoXingTu', 'exm/chart/g2TiaoXingTu', 'appstore-outlined', NULL, NULL, 49, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773976', NULL, '业务', NULL, 'biz', 'MODULE', NULL, NULL, NULL, NULL, 'profile-outlined', '#d81b43', NULL, 50, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773977', '0', '公司架构', NULL, '3xavzjxt5z', 'MENU', '1548901111999773976', 'CATALOG', '/1nlpdpnief', NULL, 'cluster-outlined', NULL, NULL, 51, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773978', '1548901111999773977', '机构管理', 'bizOrg', 'mnt1f21q40', 'MENU', '1548901111999773976', 'MENU', '/biz/org', 'biz/org/index', 'cluster-outlined', NULL, NULL, 52, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773979', '1548901111999773977', '人员管理', 'bizUser', '38dptg40lo', 'MENU', '1548901111999773976', 'MENU', '/biz/user', 'biz/user/index', 'user-outlined', NULL, NULL, 53, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1548901111999773980', '1548901111999773977', '岗位管理', 'bizPosition', 'l6b7kcqaji', 'MENU', '1548901111999773976', 'MENU', '/biz/position', 'biz/position/index', 'apartment-outlined', NULL, NULL, 54, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571129529564758017', '1548901111999773978', '新增机构', NULL, 'bizOrgAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571129929961406466', '1548901111999773978', '批量删除', NULL, 'bizOrgBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571130756155408386', '1548901111999773978', '编辑机构', NULL, 'bizOrgEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571130811058847745', '1548901111999773978', '删除机构', NULL, 'bizOrgDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571130973294526465', '1548901111999773979', '新增人员', NULL, 'bizUserAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571131043532341249', '1548901111999773979', '批量删除', NULL, 'bizUserBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571131137006600193', '1548901111999773979', '编辑人员', NULL, 'bizUserEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571131427361488898', '1548901111999773979', '授权角色', NULL, 'bizUserGrantRole', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571131544973967361', '1548901111999773979', '重置密码', NULL, 'bizUserPwdReset', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 5, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571131727656878081', '1548901111999773979', '删除人员', NULL, 'bizUserDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 6, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571132076853657601', '1548901111999773979', '启用禁用', NULL, 'bizUserUpdataStatus', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 7, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571132393993371649', '1548901111999773980', '新增岗位', NULL, 'bizPositionAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571132468178026497', '1548901111999773980', '批量删除', NULL, 'bizPositionBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571132576143605761', '1548901111999773980', '编辑岗位', NULL, 'bizPositionEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1571132658851086338', '1548901111999773980', '删除岗位', NULL, 'bizPositionDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1623378345382506498', '0', '移动端管理', NULL, NULL, 'MENU', '1809441243660816385', 'CATALOG', '/7029144034425704448', NULL, 'mobile-outlined', NULL, NULL, 50, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1623378675591671810', '1623378345382506498', '模块管理', 'mobileModuleIndex', NULL, 'MENU', '1809441243660816385', 'MENU', '/mobile/module/index', 'mobile/resource/module/index', 'build-outlined', NULL, NULL, 51, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1623378996099411969', '1623378345382506498', '菜单管理', 'mobileMenuIndex', NULL, 'MENU', '1809441243660816385', 'MENU', '/mobile/menu/index', 'mobile/resource/menu/index', 'appstore-add-outlined', NULL, NULL, 52, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1635110416263262209', '1548901111999773979', '导出个人', NULL, 'bizUserExportUserInfo', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 8, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1635110536451043329', '1548901111999773979', '批量导出', NULL, 'bizUserBatchExport', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 9, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1689891405367353346', '0', '业务字典', 'bizDict', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/dict/index', 'biz/dict/index', 'read-outlined', NULL, NULL, 12, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1689892202679377921', '1689891405367353346', '编辑字典', NULL, 'bizDictEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:08:21', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1689894316554067969', '1548901111999773426', '高德地图', 'gaodeMap', NULL, 'MENU', '1809441243660816385', 'MENU', '/exm/map/gaodeMap', 'exm/map/gaodeMap', 'environment-outlined', NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1689894577238450177', '1548901111999773426', '百度地图', 'baiduMap', NULL, 'MENU', '1809441243660816385', 'MENU', '/exm/map/baiduMap', 'exm/map/baiduMap', 'compass-outlined', NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1808377557019672577', '0', '租户管理', '租户管理', '5G75Jz1HlY', 'MENU', '1809441243660816385', 'MENU', '/tenants/tenant/index', 'tenants/tenant/index', 'apartment-outlined', NULL, 'TRUE', 1, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-07 10:14:22', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1808377557019672578', '1808377557019672577', '新增租户表', NULL, 'tenantsAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1808377557019672579', '1808377557019672577', '编辑租户表', NULL, 'tenantsEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1808377557019672580', '1808377557019672577', '删除租户表', NULL, 'tenantsDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1808377557019672581', '1808377557019672577', '批量删除租户表', NULL, 'tenantsBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1809441243660816385', NULL, '开发', NULL, 'tenant', 'MODULE', NULL, NULL, NULL, NULL, 'team-outlined', '#1677FF', NULL, 99, NULL, 'NOT_DELETE', '2024-07-06 12:16:25', '1543837863788879871', '2024-07-06 16:09:22', '1543837863788879871');
INSERT INTO `sys_resource` VALUES ('1809444056042311682', '0', '角色权限管理', NULL, NULL, 'MENU', '1548901111999770525', 'CATALOG', '/7215209745450274816', NULL, 'safety-certificate-outlined', NULL, 'TRUE', 99, NULL, 'DELETED', '2024-07-06 12:27:35', '1543837863788879871', '2024-07-06 20:24:01', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1809445352191299585', '0', '角色管理', NULL, NULL, 'MENU', '1548901111999770525', 'CATALOG', '/7215211041670565888', NULL, 'user-outlined', NULL, 'TRUE', 99, NULL, 'NOT_DELETE', '2024-07-06 12:32:44', '1543837863788879871', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1809555867404140545', '0', '系统工具', NULL, NULL, 'MENU', '1548901111999770525', 'CATALOG', '/7215321556761710592', NULL, 'database-outlined', NULL, 'TRUE', 5, NULL, 'NOT_DELETE', '2024-07-06 19:51:53', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1809564658388500482', '1548901111999771126', '角色权限', 'sysRole', NULL, 'MENU', '1809441243660816385', 'MENU', '/sys/role', 'sys/role/index', 'bulb-outlined', NULL, 'TRUE', 10, NULL, 'NOT_DELETE', '2024-07-06 20:26:49', '1543837863788879870', '2024-07-06 20:33:08', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1810553106630684674', '0', '销售', NULL, NULL, 'MENU', '1548901111999773976', 'CATALOG', '/7216318808942710784', NULL, 'money-collect-outlined', NULL, 'TRUE', 5, NULL, 'NOT_DELETE', '2024-07-09 13:54:34', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1810558809210597377', '0', '基本资料', NULL, NULL, 'MENU', '1548901111999773976', 'CATALOG', '/7216324511455514624', NULL, 'appstore-outlined', NULL, 'TRUE', 4, NULL, 'NOT_DELETE', '2024-07-09 14:17:13', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1810844576688263169', '1838847142426841090', '结算账户表管理', 'settlementaccount', 'J4sOyVfpB3', 'MENU', '1548901111999773976', 'MENU', '/biz/settlementaccount', 'biz/settlementaccount/index', NULL, NULL, 'TRUE', 99, NULL, 'NOT_DELETE', NULL, NULL, '2024-09-25 15:45:16', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1810844576688263170', '1810844576688263169', '新增结算账户表', NULL, 'settlementAccountAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1810844576688263171', '1810844576688263169', '编辑结算账户表', NULL, 'settlementAccountEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1810844576688263172', '1810844576688263169', '删除结算账户表', NULL, 'settlementAccountDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1810844576688263173', '1810844576688263169', '批量删除结算账户表', NULL, 'settlementAccountBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1812786888757051393', '1810558809210597377', '供应商管理', 'supplier', 'WGhviiQ3h4', 'MENU', '1548901111999773976', 'MENU', '/biz/supplier', 'biz/supplier/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1812786888757051394', '1812786888757051393', '新增供应商', NULL, 'supplierAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1812786888757051395', '1812786888757051393', '编辑供应商', NULL, 'supplierEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1812786888757051396', '1812786888757051393', '删除供应商', NULL, 'supplierDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1812786888757051397', '1812786888757051393', '批量删除供应商', NULL, 'supplierBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1813119068448313346', '1810553106630684674', '客户管理', 'customer', '9nzhD1DSkN', 'MENU', '1548901111999773976', 'MENU', '/biz/customer', 'biz/customer/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1813119068448313347', '1813119068448313346', '新增客户', NULL, 'customerAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1813119068448313348', '1813119068448313346', '编辑客户', NULL, 'customerEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1813119068448313349', '1813119068448313346', '删除客户', NULL, 'customerDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1813119068448313350', '1813119068448313346', '批量删除客户', NULL, 'customerBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814109706274746370', '0', '库房', NULL, NULL, 'MENU', '1548901111999773976', 'CATALOG', '/7219875394948698112', NULL, 'block-outlined', NULL, 'TRUE', 5, NULL, 'NOT_DELETE', '2024-07-19 09:27:13', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814112323436556289', '1814109706274746370', '仓库管理', 'warehouses', 'YS7uIDwuBb', 'MENU', '1548901111999773976', 'MENU', '/biz/warehouses', 'biz/warehouses/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814112323436556290', '1814112323436556289', '新增仓库', NULL, 'warehousesAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814112323436556291', '1814112323436556289', '编辑仓库', NULL, 'warehousesEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814112323436556292', '1814112323436556289', '删除仓库', NULL, 'warehousesDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814112323436556293', '1814112323436556289', '批量删除仓库', NULL, 'warehousesBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814218860070981633', '1814109706274746370', '仓库库存管理', 'inventory', '5uXfIVJRPZ', 'MENU', '1548901111999773976', 'MENU', '/biz/inventory', 'biz/inventory/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814218860070981634', '1814218860070981633', '新增仓库库存', NULL, 'inventoryAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814218860070981635', '1814218860070981633', '编辑仓库库存', NULL, 'inventoryEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814218860070981636', '1814218860070981633', '删除仓库库存', NULL, 'inventoryDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814218860070981637', '1814218860070981633', '批量删除仓库库存', NULL, 'inventoryBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814635949915140097', '1814109706274746370', '产品管理', 'bizproduct', 'prUlaoiPYr', 'MENU', '1548901111999773976', 'MENU', '/biz/bizproduct', 'biz/bizproduct/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814635949915140098', '1814635949915140097', '新增单品产品', NULL, 'bizProductAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814635949915140099', '1814635949915140097', '编辑产品', NULL, 'bizProductEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814635949915140100', '1814635949915140097', '删除产品', NULL, 'bizProductDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814635949915140101', '1814635949915140097', '批量删除产品', NULL, 'bizProductBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1814647272665317377', '1814635949915140097', '新增套件产品', NULL, 'bizKitProductAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-07-20 21:03:19', '1543837863788879870', '2024-07-20 21:03:40', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1815955692064411649', '1813119068448313346', '详情信息', NULL, 'customerDetails', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 5, NULL, 'NOT_DELETE', '2024-07-24 11:42:30', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816053395914022914', '1810553106630684674', '客户跟踪记录', 'customerfollowup', '0CkdjPU8f8', 'MENU', '1548901111999773976', 'MENU', '/biz/customerfollowup', 'biz/customerfollowup/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816053395914022915', '1816053395914022914', '新增客户跟踪记录', NULL, 'customerFollowUpAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816053395914022916', '1816053395914022914', '编辑客户跟踪记录', NULL, 'customerFollowUpEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816053395914022917', '1816053395914022914', '删除客户跟踪记录', NULL, 'customerFollowUpDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816053395914022918', '1816053395914022914', '批量删除客户跟踪记录', NULL, 'customerFollowUpBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816802034357686273', '1810553106630684674', '销售项目管理', 'saleproject', 'o1LYnh4sa2', 'MENU', '1548901111999773976', 'MENU', '/biz/saleproject', 'biz/saleproject/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816802034357686274', '1816802034357686273', '新增销售项目', NULL, 'bizSaleProjectAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816802034357686275', '1816802034357686273', '编辑销售项目', NULL, 'bizSaleProjectEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816802034357686276', '1816802034357686273', '删除销售项目', NULL, 'bizSaleProjectDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1816802034357686277', '1816802034357686273', '批量删除销售项目', NULL, 'bizSaleProjectBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1817727197953712130', '1810553106630684674', '销售项目跟踪记录管理', 'saleprojectfollowup', 'RWZTVGRAW5', 'MENU', '1548901111999773976', 'MENU', '/biz/saleprojectfollowup', 'biz/saleprojectfollowup/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1817727197953712131', '1817727197953712130', '新增销售项目跟踪记录', NULL, 'saleProjectFollowUpAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1817727197953712132', '1817727197953712130', '编辑销售项目跟踪记录', NULL, 'saleProjectFollowUpEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1817727197953712133', '1817727197953712130', '删除销售项目跟踪记录', NULL, 'saleProjectFollowUpDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1817727197953712134', '1817727197953712130', '批量删除销售项目跟踪记录', NULL, 'saleProjectFollowUpBatchDelete', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1817735149473296386', '1816802034357686273', '详细信息', NULL, 'bizSaleProjectDetail', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 5, NULL, 'NOT_DELETE', '2024-07-29 09:33:26', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1817735476461236226', '1816802034357686273', '跟进记录', NULL, 'bizSaleProjectFollow', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 6, NULL, 'NOT_DELETE', '2024-07-29 09:34:44', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1817735610410528770', '1816802034357686273', '添加跟进记录', NULL, 'bizSaleProjectFollowAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 7, NULL, 'NOT_DELETE', '2024-07-29 09:35:16', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1818468054004699138', '1816802034357686273', '申请审批', NULL, 'bizSaleProjectStartProcess', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 8, NULL, 'NOT_DELETE', '2024-07-31 10:05:44', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1819649482604236801', '0', '办公协同', NULL, NULL, 'MENU', '1548901111999773976', 'CATALOG', '/7227616101616586752', NULL, 'desktop-outlined', NULL, 'TRUE', 6, NULL, 'NOT_DELETE', '2024-08-09 18:06:01', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1820274778361561090', '1819649482604236801', '我的任务', 'biztask', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/biztask', 'biz/biztask/index', NULL, NULL, 'TRUE', 1, NULL, 'NOT_DELETE', '2024-08-05 09:45:01', '1543837863788879870', '2024-08-12 10:18:26', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1820276460294242306', '1819649482604236801', '历史任务', 'historyTask', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/historytask', 'biz/biztask/historyTask', NULL, NULL, 'TRUE', 2, NULL, 'NOT_DELETE', '2024-08-05 09:51:42', '1543837863788879870', '2024-08-12 10:18:30', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1820278807972020225', '1819649482604236801', '抄送任务', 'copyTask', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/copytask', 'biz/biztask/copytask', NULL, NULL, 'TRUE', 3, NULL, 'NOT_DELETE', '2024-08-05 10:01:02', '1543837863788879870', '2024-08-12 10:18:35', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1824263976829575169', '1819649482604236801', '我发起的', 'mystarttask', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/biztask/mystarttask', 'biz/biztask/mystarttask', NULL, NULL, 'TRUE', 2, NULL, 'NOT_DELETE', '2024-08-16 09:56:40', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1826071372946124802', '1816802034357686273', '作废销售项目', NULL, 'bizSaleProjectRepeal', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', '2024-08-21 09:38:37', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1826075170464772098', '1816802034357686273', '批量作废', NULL, 'bizSaleProjectBatchRepeal', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-08-21 09:53:42', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1827262489490296833', '1820274778361561090', '审批项目收款', NULL, 'Process_sale_project_play-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 2, NULL, 'NOT_DELETE', '2024-08-24 16:31:41', '1543837863788879870', '2024-08-24 16:31:48', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1827262879963222018', '1820274778361561090', '审批项目确认', NULL, 'Process_sale_project_init-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', '2024-08-24 16:33:14', '1543837863788879870', '2024-08-24 16:33:23', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1827263191730032641', '1820274778361561090', '项目收款-财务审批', NULL, 'Process_sale_project_play-Activity_payment_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-08-24 16:34:28', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1829322725852094466', '1820274778361561090', '项目发货审批', NULL, 'Process_sale_project_delivery-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 4, NULL, 'NOT_DELETE', '2024-08-30 08:58:20', '1543837863788879870', '2024-08-30 08:58:54', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1830858241248546818', '1810553106630684674', '报备项目表', 'publicList', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/saleproject/public/list', 'biz/saleproject/publicList', NULL, NULL, 'TRUE', 100, NULL, 'NOT_DELETE', '2024-09-03 14:39:55', '1543837863788879870', '2024-09-03 14:43:31', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1831247815078510593', '1819649482604236801', '发起流程', 'processList', NULL, 'MENU', '1548901111999773976', 'MENU', '/biz/biztask/processList', 'biz/biztask/processList', NULL, NULL, 'TRUE', 0, NULL, 'NOT_DELETE', '2024-09-04 16:27:57', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1833711100927397890', '1820274778361561090', '同意采购申请', NULL, 'Process_procure-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-11 11:36:10', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1833756117029081090', '1814109706274746370', '采购单管理', 'bizpurchaseorder', 'NQ4fvA1Njn', 'MENU', '1548901111999773976', 'MENU', '/biz/bizpurchaseorder', 'biz/bizpurchaseorder/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1833756117037469698', '1833756117029081090', '新增采购单', NULL, 'bizPurchaseOrderAdd', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1834866213494702081', '1820274778361561090', '报销支出-财务审批', NULL, 'Process_reimbursement-Activity_pay_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-14 16:06:10', '1543837863788879870', '2024-09-14 16:06:57', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1834866337444773890', '1820274778361561090', '报销支出管理员审批', NULL, 'Process_reimbursement-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-14 16:06:40', '1543837863788879870', '2024-09-14 16:06:47', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1836307323811168258', '1809555867404140545', '系统配置', 'sysConfig', NULL, 'MENU', '1548901111999770525', 'MENU', '/sys/sysConfig/index', 'sys/config/index', 'setting-outlined', NULL, 'TRUE', 1, NULL, 'NOT_DELETE', '2024-09-18 15:32:38', '1543837863788879870', '2024-09-18 15:33:46', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1836928773807013889', '1820274778361561090', '项目审批补货审批', NULL, 'Process_project_reissue_product-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-20 08:42:03', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1838847142426841090', '0', '财务', NULL, NULL, 'MENU', '1548901111999773976', 'CATALOG', '/7244612831595728896', NULL, 'pay-circle-outlined', NULL, 'TRUE', 6, NULL, 'NOT_DELETE', '2024-09-25 15:44:58', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1838874752892567553', '1838847142426841090', '开票信息表管理', 'saleprojectinvoicing', 'Txc7DtafwT', 'MENU', '1548901111999773976', 'MENU', '/biz/saleprojectinvoicing', 'biz/saleprojectinvoicing/index', NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1838874752892567555', '1838874752892567553', '编辑开票信息表', NULL, 'bizSaleProjectInvoicingEdit', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 3, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1839195647221698561', '1820274778361561090', '同意财务收款', NULL, 'Process_payment-Activity_payment_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 99, NULL, 'NOT_DELETE', '2024-09-26 14:49:48', '1543837863788879870', NULL, NULL);
INSERT INTO `sys_resource` VALUES ('1839195868051804162', '1820274778361561090', '收款审批权限', NULL, 'Process_payment-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-26 14:50:40', '1543837863788879870', '2024-09-26 14:50:47', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1839581867168845826', '1820274778361561090', '采购申请采购审批', NULL, 'Process_procure-Activity_procure_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-27 16:24:30', '1543837863788879870', '2024-09-29 14:51:12', '1543837863788879870');
INSERT INTO `sys_resource` VALUES ('1840283106990997505', '1820274778361561090', '采购入库审批', NULL, 'Process_procure_in_warehouse-Activity_approval', 'BUTTON', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, NULL, 'NOT_DELETE', '2024-09-29 14:50:58', '1543837863788879870', NULL, NULL);

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `ORG_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '组织id',
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `CODE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '编码',
  `CATEGORY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '分类',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES ('1570687866138206208', NULL, '超级管理员', 'superAdmin', 'GLOBAL', 1, NULL, 'NOT_DELETE', NULL, NULL, NULL, NULL, '1');
INSERT INTO `sys_role` VALUES ('1570687866138206209', NULL, '业务管理员', 'bizAdmin', 'GLOBAL', 2, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-06 15:51:02', '1543837863788879871', '1');
INSERT INTO `sys_role` VALUES ('1809445918292316161', NULL, '超级租户管理员', 'tenantAdmin', 'GLOBAL', 1, NULL, 'NOT_DELETE', '2024-07-06 12:34:59', '', '2024-07-06 21:07:21', '1543837863788879870', '0');

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
                             `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                             `AVATAR` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '头像',
                             `SIGNATURE` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '签名',
                             `ACCOUNT` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账号',
                             `PASSWORD` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '密码',
                             `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
                             `NICKNAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '昵称',
                             `GENDER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '性别',
                             `AGE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '年龄',
                             `BIRTHDAY` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '出生日期',
                             `NATION` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '民族',
                             `NATIVE_PLACE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '籍贯',
                             `HOME_ADDRESS` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '家庭住址',
                             `MAILING_ADDRESS` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '通信地址',
                             `ID_CARD_TYPE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '证件类型',
                             `ID_CARD_NUMBER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '证件号码',
                             `CULTURE_LEVEL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '文化程度',
                             `POLITICAL_OUTLOOK` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '政治面貌',
                             `COLLEGE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '毕业院校',
                             `EDUCATION` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '学历',
                             `EDU_LENGTH` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '学制',
                             `DEGREE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '学位',
                             `PHONE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机',
                             `EMAIL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮箱',
                             `HOME_TEL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '家庭电话',
                             `OFFICE_TEL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '办公电话',
                             `EMERGENCY_CONTACT` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '紧急联系人',
                             `EMERGENCY_PHONE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '紧急联系人电话',
                             `EMERGENCY_ADDRESS` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '紧急联系人地址',
                             `EMP_NO` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '员工编号',
                             `ENTRY_DATE` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '入职日期',
                             `ORG_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '机构id',
                             `POSITION_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '职位id',
                             `POSITION_LEVEL` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '职级',
                             `DIRECTOR_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '主管id',
                             `POSITION_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '兼任信息',
                             `LAST_LOGIN_IP` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上次登录ip',
                             `LAST_LOGIN_ADDRESS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '上次登录地点',
                             `LAST_LOGIN_TIME` datetime NULL DEFAULT NULL COMMENT '上次登录时间',
                             `LAST_LOGIN_DEVICE` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '上次登录设备',
                             `LATEST_LOGIN_IP` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最新登录ip',
                             `LATEST_LOGIN_ADDRESS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '最新登录地点',
                             `LATEST_LOGIN_TIME` datetime NULL DEFAULT NULL COMMENT '最新登录时间',
                             `LATEST_LOGIN_DEVICE` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '最新登录设备',
                             `USER_STATUS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '用户状态',
                             `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
                             `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
                             `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                             `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                             `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                             `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                             `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                             `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                             `BANK_NAME` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '开户行',
                             `BANK_ACCOUNT` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '开户行账号',
                             PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES ('1543837863788879870', 'data:image/jpg;base64,/9j/4AAQSkZJRgABAgAAAQABAAD/2wBDAAgGBgcGBQgHBwcJCQgKDBQNDAsLDBkSEw8UHRofHh0aHBwgJC4nICIsIxwcKDcpLDAxNDQ0Hyc5PTgyPC4zNDL/2wBDAQkJCQwLDBgNDRgyIRwhMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjL/wAARCABkAGQDASIAAhEBAxEB/8QAHwAAAQUBAQEBAQEAAAAAAAAAAAECAwQFBgcICQoL/8QAtRAAAgEDAwIEAwUFBAQAAAF9AQIDAAQRBRIhMUEGE1FhByJxFDKBkaEII0KxwRVS0fAkM2JyggkKFhcYGRolJicoKSo0NTY3ODk6Q0RFRkdISUpTVFVWV1hZWmNkZWZnaGlqc3R1dnd4eXqDhIWGh4iJipKTlJWWl5iZmqKjpKWmp6ipqrKztLW2t7i5usLDxMXGx8jJytLT1NXW19jZ2uHi4+Tl5ufo6erx8vP09fb3+Pn6/8QAHwEAAwEBAQEBAQEBAQAAAAAAAAECAwQFBgcICQoL/8QAtREAAgECBAQDBAcFBAQAAQJ3AAECAxEEBSExBhJBUQdhcRMiMoEIFEKRobHBCSMzUvAVYnLRChYkNOEl8RcYGRomJygpKjU2Nzg5OkNERUZHSElKU1RVVldYWVpjZGVmZ2hpanN0dXZ3eHl6goOEhYaHiImKkpOUlZaXmJmaoqOkpaanqKmqsrO0tba3uLm6wsPExcbHyMnK0tPU1dbX2Nna4uPk5ebn6Onq8vP09fb3+Pn6/9oADAMBAAIRAxEAPwCeiiivzs/RQooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACtfw7of8Ab9/JbfaPI2RGTds3Z5AxjI9af4VisbjXoINQiEkUmVUEkAP2z6+mPeus0PSv7J8c38KLiF7YyRf7pdePwOR+FejgsH7VwnLWLdmjzsbjPZKcI6SSun8zmNM8Nf2jr97pf2vy/s2/955ed21gvTPHX1rIvrb7FqFza79/kytHuxjODjOK7bwz/wAj9rP/AG2/9Gim6NolvqHiPXLu+iV7WKeVAH6bixJP4D+dbfUY1IRVNWk5NfJGP16VOcnUd4qMXbzZyejaRPrWopaw5UHmSTGQi+tbGoeBdVt7nZZIbuLaD5hKR8+mC2a2fCqvNp2r/wBn3MdlbGY+W7xbmjXHXJI7evSrpGnyaXa2c3iS1ZoJNzTJNsZ19Mh+vvz9K1oYCjKinNavW90utrK/33sZV8wrRrtQei0tZvpe7t91rnLaP4NvNRubqG5k+yfZyFY7Q+WIzjg46Y79xVa78JazaRzzPaHyIgzFzIn3R3wGPbtXbXEtj9ha0svEdjbRl1YMXV346gsX5yf04qr4ksW1TTZdSttXQxQQEOtvkrKQOQSHx+nfvV1MuoKk+VNyWuklr/w3orkU8xruquZpRemsXp/w/q7Hm9FFFeAe+FFFFABRRRQA+KR4ZUljYq6MGUjsR0r1rS9X03V72CSGQNeC1LOqjhASuQT65A/WvO/DmnaZqN1Mmp3n2WNUyjeaqZOenzCu00ax8N6Hdvc22sxO7oYyJbqMjGQe2PSvcylVIe9dcr3u9dDw82dKfu2fMtrLTUoeGf8AkftZ/wC23/o0U/X9csLPRb6xsJf9KmuZEmUjDAliWPuOwrSsYvD2n6vdalFrEDTXG7er3MZUbmDHHfqPWs670DwreXk91Jrah5pGkYLdxYBJyccV1unVhQcKbjduXXo+xyKpSnXU6ilZKPTqu5y3hSCK58TWcU8SSxsX3I6hgfkbsa76702GO5dYNJ0ExjGPOwrdO4CGuR0K3trXx/DBZzedbo7hJNwbcPLPccGux1G082/kf+ztFmzj57lsSHgdfkP8+lZ5dTth5JrVSt+C8maZjU5sRFp6OKf4vzRW+wf9Qjw5/wB9/wD2uuf8eW1jbNYfYoLaLcJN/kIq5+7jOPxrf+wD/oE+HP8Avv8A+11leNrC1tdFspYbO0gleQbzboAD8pyAQBkZq8ZC+Gnp2/P0RGDnbEw17/l6s4SiiivmT6YKKKKACiiigAooooAKKKKAJIZ5beVZYJXikXo6MVI/EUTTzXMrSzyvLI3V3YsT+JqOind2t0FZXv1Cp5b26ngSGa5mkijxsR5CVXAwMA9OKgooTa2BpPVhRRRSGFFFFABRRRQAUUUUAFFFFABRRRQAUUUUAFFFFABRRRQAUUUUAFFFFABRRRQAUUUUAFFFFABRRRQAUUUUAf/Z', NULL, 'tenantAdmin', '207cf410532f92a47dee245ce9b11ff71f578ebd763eb3bbea44ebd043d018fb', '租户管理', NULL, '男', NULL, '1995-01-01', '汉', NULL, NULL, NULL, '身份证', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'tenantAdmin@qq.com', NULL, NULL, NULL, NULL, NULL, '000', '2022-07-04', NULL, NULL, NULL, NULL, NULL, '127.0.0.1', '内网IP|内网IP', '2024-07-07 09:56:08', 'PC', '127.0.0.1', '内网IP|内网IP', '2024-07-07 10:17:05', 'PC', 'ENABLE', NULL, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-07 10:17:05', '-1', '0');
INSERT INTO `sys_user` VALUES ('1543837863788879871', 'data:image/jpg;base64,/9j/4AAQSkZJRgABAgAAAQABAAD/2wBDAAgGBgcGBQgHBwcJCQgKDBQNDAsLDBkSEw8UHRofHh0aHBwgJC4nICIsIxwcKDcpLDAxNDQ0Hyc5PTgyPC4zNDL/2wBDAQkJCQwLDBgNDRgyIRwhMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjL/wAARCABkAGQDASIAAhEBAxEB/8QAHwAAAQUBAQEBAQEAAAAAAAAAAAECAwQFBgcICQoL/8QAtRAAAgEDAwIEAwUFBAQAAAF9AQIDAAQRBRIhMUEGE1FhByJxFDKBkaEII0KxwRVS0fAkM2JyggkKFhcYGRolJicoKSo0NTY3ODk6Q0RFRkdISUpTVFVWV1hZWmNkZWZnaGlqc3R1dnd4eXqDhIWGh4iJipKTlJWWl5iZmqKjpKWmp6ipqrKztLW2t7i5usLDxMXGx8jJytLT1NXW19jZ2uHi4+Tl5ufo6erx8vP09fb3+Pn6/8QAHwEAAwEBAQEBAQEBAQAAAAAAAAECAwQFBgcICQoL/8QAtREAAgECBAQDBAcFBAQAAQJ3AAECAxEEBSExBhJBUQdhcRMiMoEIFEKRobHBCSMzUvAVYnLRChYkNOEl8RcYGRomJygpKjU2Nzg5OkNERUZHSElKU1RVVldYWVpjZGVmZ2hpanN0dXZ3eHl6goOEhYaHiImKkpOUlZaXmJmaoqOkpaanqKmqsrO0tba3uLm6wsPExcbHyMnK0tPU1dbX2Nna4uPk5ebn6Onq8vP09fb3+Pn6/9oADAMBAAIRAxEAPwDKooorrMAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACuivfC32Twja699s3+ewXyPKxtzn+LPPT0p/ghtUh1p7nSrBbyWOIho2lCAAkc5Jr1e4vdbTRIbiHSkk1FiPMtTOoCDnPzZwe351nKTTKirnlukeAdV1rS4dQtrizSGbdtWR2DDDFecKe4q9/wqzXP+frT/APv4/wD8RWnpurab4c/tTVL+ZzrM00itYA58pi27aMEgjJHzf1q/o11pfhuxv9Rn8Qw3s14qzCPIDA4JAChicktScpDSR5zoOhXOv6qllb8L1kl25Ea9z/gK3dT+G+s2t35enxm+h2gmYlIufTBfP41r/D2K8l8N6oLe/hsx5mPOaAMU+Xls7h29elbBGly6PZWFx4ss3a3kDPOlwEeRe65EnU+pz9KHJ3BRVjjdC8A32q3d7Bdy/YfspCMSgky5GcDDAdMHr3FU77wPr9jFcXD2J+zQhnMhljzsHOcBienavQ7mbTjpz2On+K9Os4i6srmRZJMDqCxf5skdT246VT8Wac+s6RNq1prsbQ21uyyJaglJiByCQ5A+mO/OaFN3DlVjyaiiitSAooooAKKKKAOm8CLcTeJYrSC8ntUmRhI8BAbAUkdQR1A7V6Po73l1pet2z6pKskF7LbxXUoBaNQq4J6A9TXC/DNIT4mklllRDHbsUDHBJ4zj6DNdxbapoXijRby3t7qO2lvARMhIDhsAZwevAHPtWM9zSOxBobXml6FrrwyHUryG8kZXCf65tiHopP6VY0DWdY1ez1L+1dLax8qMeXuidN+Q2fvdcYH51U0rwprWh2rWumeIIFgZzIQ9oCckAep7AVfOk+JZI2STxJAAwIIFgp4/76qXYaueXeCreC78X2EFzDHNExfdHIoZT8jHkGvTL3SIIrt0ttE8NGEY2mfCP07gRnHPvXAeEbeOz+I1tbRTeckUsqCTbt3YRhnGTXoeq2Qm1KWT+yvD0+cfvLx8Sngfe+Q/hz0xVTepMdin/AGZ/1A/Cn/ff/wBqrmPiVaabavpn9n29pDuEm/7Oirn7uM4/Gun/ALNH/QD8J/8Afz/7VWJ8Q9NsrPw/p80FhZW07yjzGtYwAfkJIBABIzRF6jex5vRRRWxmFFFFABRRRQA5HaNgyMVYdCDg02iigAooooAkguJrWdZreaSGVfuvGxVh24Ipbi4nu52nuZpJpWxukkYsxwMck1FRQAVYmv7y5t47ee7nlgiwI43kLKmBgYBOBxVeigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooA/9k=', NULL, 'superAdmin', '207cf410532f92a47dee245ce9b11ff71f578ebd763eb3bbea44ebd043d018fb', '超管', NULL, '男', NULL, '1990-01-01', '汉', '', '', '', '身份证', '', NULL, NULL, NULL, NULL, NULL, NULL, '', 'superAdmin@foxmail.com', NULL, NULL, '', '', '', '0000', '2022-07-04', '1543842934270394368', '1543899639134019584', 'C1', NULL, NULL, '127.0.0.1', '内网IP|内网IP', '2024-07-07 10:14:54', 'PC', '127.0.0.1', '内网IP|内网IP', '2024-07-07 12:11:35', 'PC', 'ENABLE', 1, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-07 12:11:35', '-1', '1');
INSERT INTO `sys_user` VALUES ('1543837863788879873', 'data:image/jpg;base64,/9j/4AAQSkZJRgABAgAAAQABAAD/2wBDAAgGBgcGBQgHBwcJCQgKDBQNDAsLDBkSEw8UHRofHh0aHBwgJC4nICIsIxwcKDcpLDAxNDQ0Hyc5PTgyPC4zNDL/2wBDAQkJCQwLDBgNDRgyIRwhMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjIyMjL/wAARCABkAGQDASIAAhEBAxEB/8QAHwAAAQUBAQEBAQEAAAAAAAAAAAECAwQFBgcICQoL/8QAtRAAAgEDAwIEAwUFBAQAAAF9AQIDAAQRBRIhMUEGE1FhByJxFDKBkaEII0KxwRVS0fAkM2JyggkKFhcYGRolJicoKSo0NTY3ODk6Q0RFRkdISUpTVFVWV1hZWmNkZWZnaGlqc3R1dnd4eXqDhIWGh4iJipKTlJWWl5iZmqKjpKWmp6ipqrKztLW2t7i5usLDxMXGx8jJytLT1NXW19jZ2uHi4+Tl5ufo6erx8vP09fb3+Pn6/8QAHwEAAwEBAQEBAQEBAQAAAAAAAAECAwQFBgcICQoL/8QAtREAAgECBAQDBAcFBAQAAQJ3AAECAxEEBSExBhJBUQdhcRMiMoEIFEKRobHBCSMzUvAVYnLRChYkNOEl8RcYGRomJygpKjU2Nzg5OkNERUZHSElKU1RVVldYWVpjZGVmZ2hpanN0dXZ3eHl6goOEhYaHiImKkpOUlZaXmJmaoqOkpaanqKmqsrO0tba3uLm6wsPExcbHyMnK0tPU1dbX2Nna4uPk5ebn6Onq8vP09fb3+Pn6/9oADAMBAAIRAxEAPwCeiiivzs/RQooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACiiigAooooAKKKKACtfw7of8Ab9/JbfaPI2RGTds3Z5AxjI9af4VisbjXoINQiEkUmVUEkAP2z6+mPeus0PSv7J8c38KLiF7YyRf7pdePwOR+FejgsH7VwnLWLdmjzsbjPZKcI6SSun8zmNM8Nf2jr97pf2vy/s2/955ed21gvTPHX1rIvrb7FqFza79/kytHuxjODjOK7bwz/wAj9rP/AG2/9Gim6NolvqHiPXLu+iV7WKeVAH6bixJP4D+dbfUY1IRVNWk5NfJGP16VOcnUd4qMXbzZyejaRPrWopaw5UHmSTGQi+tbGoeBdVt7nZZIbuLaD5hKR8+mC2a2fCqvNp2r/wBn3MdlbGY+W7xbmjXHXJI7evSrpGnyaXa2c3iS1ZoJNzTJNsZ19Mh+vvz9K1oYCjKinNavW90utrK/33sZV8wrRrtQei0tZvpe7t91rnLaP4NvNRubqG5k+yfZyFY7Q+WIzjg46Y79xVa78JazaRzzPaHyIgzFzIn3R3wGPbtXbXEtj9ha0svEdjbRl1YMXV346gsX5yf04qr4ksW1TTZdSttXQxQQEOtvkrKQOQSHx+nfvV1MuoKk+VNyWuklr/w3orkU8xruquZpRemsXp/w/q7Hm9FFFeAe+FFFFABRRRQA+KR4ZUljYq6MGUjsR0r1rS9X03V72CSGQNeC1LOqjhASuQT65A/WvO/DmnaZqN1Mmp3n2WNUyjeaqZOenzCu00ax8N6Hdvc22sxO7oYyJbqMjGQe2PSvcylVIe9dcr3u9dDw82dKfu2fMtrLTUoeGf8AkftZ/wC23/o0U/X9csLPRb6xsJf9KmuZEmUjDAliWPuOwrSsYvD2n6vdalFrEDTXG7er3MZUbmDHHfqPWs670DwreXk91Jrah5pGkYLdxYBJyccV1unVhQcKbjduXXo+xyKpSnXU6ilZKPTqu5y3hSCK58TWcU8SSxsX3I6hgfkbsa76702GO5dYNJ0ExjGPOwrdO4CGuR0K3trXx/DBZzedbo7hJNwbcPLPccGux1G082/kf+ztFmzj57lsSHgdfkP8+lZ5dTth5JrVSt+C8maZjU5sRFp6OKf4vzRW+wf9Qjw5/wB9/wD2uuf8eW1jbNYfYoLaLcJN/kIq5+7jOPxrf+wD/oE+HP8Avv8A+11leNrC1tdFspYbO0gleQbzboAD8pyAQBkZq8ZC+Gnp2/P0RGDnbEw17/l6s4SiiivmT6YKKKKACiiigAooooAKKKKAJIZ5beVZYJXikXo6MVI/EUTTzXMrSzyvLI3V3YsT+JqOind2t0FZXv1Cp5b26ngSGa5mkijxsR5CVXAwMA9OKgooTa2BpPVhRRRSGFFFFABRRRQAUUUUAFFFFABRRRQAUUUUAFFFFABRRRQAUUUUAFFFFABRRRQAUUUUAFFFFABRRRQAUUUUAf/Z', NULL, 'bizAdmin', '207cf410532f92a47dee245ce9b11ff71f578ebd763eb3bbea44ebd043d018fb', '业管', NULL, '男', NULL, '1995-01-01', '汉', '', '', '', '身份证', '', NULL, NULL, NULL, NULL, NULL, NULL, '', 'bizAdmin@foxmail.com', NULL, NULL, '', '', '', '0001', '2022-07-04', '1543842934270394368', '1543899639134019584', 'C1', NULL, NULL, '127.0.0.1', '内网IP|内网IP', '2024-07-07 09:53:52', 'PC', '127.0.0.1', '内网IP|内网IP', '2024-07-07 09:55:22', 'PC', 'ENABLE', 2, NULL, 'NOT_DELETE', NULL, NULL, '2024-07-07 09:55:22', '-1', '1');

-- ----------------------------
-- Table structure for tenants
-- ----------------------------
DROP TABLE IF EXISTS `tenants`;
CREATE TABLE `tenants`  (
  `Tenant_ID` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '租户id',
  `Tenant_Name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '租户名称',
  `CODE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '租户编码',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  PRIMARY KEY (`Tenant_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '租户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of tenants
-- ----------------------------
INSERT INTO `tenants` VALUES ('0', '系统租户', 'tenant', '2024-07-07 10:34:51', 'NOT_DELETE', NULL, NULL, NULL);
INSERT INTO `tenants` VALUES ('1', '福地科技', 'fdkj', '2024-07-10 10:34:25', 'NOT_DELETE', NULL, NULL, '');

-- ----------------------------
-- Table structure for warehouses
-- ----------------------------
DROP TABLE IF EXISTS `warehouses`;
CREATE TABLE `warehouses`  (
  `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '仓库名称',
  `CODE` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '仓库编码',
  `ADDRESS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '仓库地址',
  `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序码',
  `USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '仓库负责人',
  `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
  `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
  `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
  `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
  `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
  `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统仓库表' ROW_FORMAT = DYNAMIC;

SET FOREIGN_KEY_CHECKS = 1;




DROP TABLE IF EXISTS `settlement_account`;
CREATE TABLE `settlement_account`  (
                                       `ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
                                       `ACCOUNT_NAME` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账户名称',
                                       `ACCOUNT_NUMBER` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账户编号',
                                       `INITIAL_AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '初始资金',
                                       `CURRENT_AMOUNT` decimal(15, 2) NOT NULL DEFAULT 0.00 COMMENT '当前金额',
                                       `ACCOUNT_STATUS` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '账户状态',
                                       `SORT_CODE` int(11) NULL DEFAULT NULL COMMENT '排序编码',
                                       `DELETE_FLAG` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '删除标志',
                                       `CREATE_TIME` datetime NULL DEFAULT NULL COMMENT '创建时间',
                                       `CREATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建用户',
                                       `UPDATE_TIME` datetime NULL DEFAULT NULL COMMENT '修改时间',
                                       `UPDATE_USER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '修改用户',
                                       `EXT_JSON` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '扩展信息',
                                       `TENANT_ID` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '租户id',
                                       `VERSION` int(11) NOT NULL DEFAULT 0 COMMENT '版本号乐观锁标记',
                                       PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '结算账户表' ROW_FORMAT = DYNAMIC;

SET FOREIGN_KEY_CHECKS = 1;

-- ----------------------------
-- Records of warehouses
-- ----------------------------

