/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80028
 Source Host           : localhost:3306
 Source Schema         : hospital

 Target Server Type    : MySQL
 Target Server Version : 80028
 File Encoding         : 65001

 Date: 17/02/2024 11:03:07
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for child_info
-- ----------------------------
DROP TABLE IF EXISTS `child_info`;
CREATE TABLE `child_info`
(
    `id`           bigint                                                NOT NULL AUTO_INCREMENT,
    `identity`     char(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin    NOT NULL,
    `name`         varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `gender`       char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin     NULL DEFAULT NULL,
    `nationality`  varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `domicile`     varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `registration` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin     NULL DEFAULT NULL,
    `father_name`  varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `mother_name`  varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `home_address` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `phone`        char(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin    NULL DEFAULT NULL,
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `id` (`id` ASC) USING BTREE,
    UNIQUE INDEX `identity` (`identity` ASC) USING BTREE,
    INDEX `identity_index` (`identity` ASC) USING BTREE,
    INDEX `name_index` (`name` ASC) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_bin
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for inspect_info
-- ----------------------------
DROP TABLE IF EXISTS `inspect_info`;
CREATE TABLE `inspect_info`
(
    `id`                 bigint                                                NOT NULL AUTO_INCREMENT,
    `child_id`           bigint                                                NOT NULL,
    `child_identity`     char(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin    NOT NULL,
    `user_id`            int                                                   NOT NULL,
    `age`                int                                                        DEFAULT NULL COMMENT '年龄（月份）',
    `school_name`        varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin,
    `class_name`         varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin,
    `height`             float                                                 NULL DEFAULT NULL COMMENT 'cm',
    `weight`             float                                                 NULL DEFAULT NULL COMMENT 'kg',
    `hb`                 float                                                 NULL DEFAULT NULL,
    `spirit`             varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `tooth_num`          int                                                   NULL DEFAULT NULL,
    `decayed_tooth_num`  int                                                   NULL DEFAULT NULL,
    `oral_ills`          varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `naked_eye_vision_l` float                                                 NULL DEFAULT NULL,
    `naked_eye_vision_r` float                                                 NULL DEFAULT NULL,
    `sph_l`              float                                                 NULL DEFAULT NULL COMMENT '球镜（左）',
    `sph_r`              float                                                 NULL DEFAULT NULL COMMENT '球镜（右）',
    `cyl_l`              float                                                 NULL DEFAULT NULL COMMENT '柱镜（左）',
    `cyl_r`              float                                                 NULL DEFAULT NULL COMMENT '柱镜（右）',
    `axis_l`             int                                                   NULL DEFAULT NULL COMMENT '轴位（左）',
    `axis_r`             int                                                   NULL DEFAULT NULL COMMENT '轴位（右）',
    `inspect_time`       date                                                  NOT NULL,
    `inspect_type`       int                                                   NOT NULL COMMENT '体检类型,1所辖幼儿园，2其他幼儿园，3入托体检',
    `age_height`         varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `age_weight`         varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `height_weight`      varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `hb_evaluate`        varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `eyesight`           varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `refraction`         varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `eye_sight_ills`     varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    `other`              varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE INDEX `id` (`id` ASC) USING BTREE,
    INDEX `find_old_data_when_insert` (`inspect_time` ASC, `user_id` ASC, `child_identity` ASC) USING BTREE,
    INDEX `find_data_by_child_id_index` (`child_id` ASC, `user_id` ASC) USING BTREE
) ENGINE = InnoDB
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_bin
  ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for user_info
-- ----------------------------
DROP TABLE IF EXISTS `user_info`;
CREATE TABLE `user_info`
(
    `id`       bigint                                                NOT NULL AUTO_INCREMENT COMMENT '主键',
    `username` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '账号',
    `password` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '密码',
    `firm`     varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '所在单位',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 2
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_bin
  ROW_FORMAT = Dynamic;

DROP TABLE IF EXISTS `upload_status`;
CREATE TABLE `upload_status`
(
    `inspect_id`  bigint NOT NULL COMMENT '体检数据id',
    `status`      int    NOT NULL DEFAULT 0 COMMENT '状态(0初试状态，1异常退出状态，2正常被上传，3已经被上传过，4无法建立档案，5未参加体检)',
    `need_upload` bool   NOT NULL DEFAULT TRUE COMMENT '是否需要被上传',
    `message`     varchar(100)    DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`inspect_id`) USING BTREE
) ENGINE = InnoDB
  AUTO_INCREMENT = 2
  CHARACTER SET = utf8mb4
  COLLATE = utf8mb4_bin
  ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;

INSERT INTO `user_info`(`id`, `username`, `password`, `firm`) VALUE (1, 'test', 'test', 'test');
INSERT INTO `user_info`(`id`, `username`, `password`, `firm`) VALUE (2, 'xyfy', 'xyfy8180ebk', '襄垣妇幼');