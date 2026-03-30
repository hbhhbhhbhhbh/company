ALTER TABLE `product_table`
ADD COLUMN `product_price` varchar(64) NULL DEFAULT NULL AFTER `product_name`,
ADD COLUMN `product_model` varchar(255) NULL DEFAULT NULL AFTER `product_price`,
ADD COLUMN `category_id` int(11) NULL DEFAULT NULL AFTER `product_brief`,
ADD COLUMN `product_images` text NULL AFTER `category_id`;

UPDATE `product_table`
SET `product_images` = IFNULL(NULLIF(`product_images`, ''), `product_image`);
