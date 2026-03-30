ALTER TABLE `company_information`
ADD COLUMN `company_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL AFTER `id`,
ADD COLUMN `company_partners` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL AFTER `company_content`;

UPDATE `company_information`
SET `company_name` = IFNULL(`company_name`, '空想家'),
    `company_partners` = IFNULL(`company_partners`, '')
WHERE `id` = 1;
