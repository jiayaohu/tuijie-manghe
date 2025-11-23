<?php

/**
 * A helper file for Dcat Admin, to provide autocomplete information to your IDE
 *
 * This file should not be included in your code, only analyzed by your IDE!
 *
 * @author jqh <841324345@qq.com>
 */
namespace Dcat\Admin {
    use Illuminate\Support\Collection;

    /**
     * @property Grid\Column|Collection id
     * @property Grid\Column|Collection name
     * @property Grid\Column|Collection type
     * @property Grid\Column|Collection version
     * @property Grid\Column|Collection detail
     * @property Grid\Column|Collection created_at
     * @property Grid\Column|Collection updated_at
     * @property Grid\Column|Collection is_enabled
     * @property Grid\Column|Collection parent_id
     * @property Grid\Column|Collection order
     * @property Grid\Column|Collection icon
     * @property Grid\Column|Collection uri
     * @property Grid\Column|Collection extension
     * @property Grid\Column|Collection permission_id
     * @property Grid\Column|Collection menu_id
     * @property Grid\Column|Collection slug
     * @property Grid\Column|Collection http_method
     * @property Grid\Column|Collection http_path
     * @property Grid\Column|Collection role_id
     * @property Grid\Column|Collection user_id
     * @property Grid\Column|Collection value
     * @property Grid\Column|Collection username
     * @property Grid\Column|Collection password
     * @property Grid\Column|Collection avatar
     * @property Grid\Column|Collection remember_token
     * @property Grid\Column|Collection company
     * @property Grid\Column|Collection jingka
     * @property Grid\Column|Collection id_card
     * @property Grid\Column|Collection phone
     * @property Grid\Column|Collection status
     * @property Grid\Column|Collection zhuti
     * @property Grid\Column|Collection content
     * @property Grid\Column|Collection day
     * @property Grid\Column|Collection shijian_id
     * @property Grid\Column|Collection img
     * @property Grid\Column|Collection look_num
     * @property Grid\Column|Collection sort
     * @property Grid\Column|Collection is_jump
     * @property Grid\Column|Collection article_id
     * @property Grid\Column|Collection deleted_at
     * @property Grid\Column|Collection price
     * @property Grid\Column|Collection fangshi
     * @property Grid\Column|Collection code
     * @property Grid\Column|Collection uuid
     * @property Grid\Column|Collection connection
     * @property Grid\Column|Collection queue
     * @property Grid\Column|Collection payload
     * @property Grid\Column|Collection exception
     * @property Grid\Column|Collection failed_at
     * @property Grid\Column|Collection classify_id
     * @property Grid\Column|Collection gonghui
     * @property Grid\Column|Collection danwei
     * @property Grid\Column|Collection certificate_type
     * @property Grid\Column|Collection certificate_num
     * @property Grid\Column|Collection sex
     * @property Grid\Column|Collection birthday
     * @property Grid\Column|Collection country
     * @property Grid\Column|Collection live
     * @property Grid\Column|Collection employment_status
     * @property Grid\Column|Collection education
     * @property Grid\Column|Collection zzmm
     * @property Grid\Column|Collection occupation_type
     * @property Grid\Column|Collection images
     * @property Grid\Column|Collection email
     * @property Grid\Column|Collection token
     * @property Grid\Column|Collection tokenable_type
     * @property Grid\Column|Collection tokenable_id
     * @property Grid\Column|Collection abilities
     * @property Grid\Column|Collection last_used_at
     * @property Grid\Column|Collection alias
     * @property Grid\Column|Collection start
     * @property Grid\Column|Collection end
     * @property Grid\Column|Collection num
     * @property Grid\Column|Collection province_id
     * @property Grid\Column|Collection city_id
     * @property Grid\Column|Collection district_id
     * @property Grid\Column|Collection address
     * @property Grid\Column|Collection long
     * @property Grid\Column|Collection lat
     * @property Grid\Column|Collection openid
     * @property Grid\Column|Collection erweima
     * @property Grid\Column|Collection session_key
     * @property Grid\Column|Collection api_token
     * @property Grid\Column|Collection apply_id
     *
     * @method Grid\Column|Collection id(string $label = null)
     * @method Grid\Column|Collection name(string $label = null)
     * @method Grid\Column|Collection type(string $label = null)
     * @method Grid\Column|Collection version(string $label = null)
     * @method Grid\Column|Collection detail(string $label = null)
     * @method Grid\Column|Collection created_at(string $label = null)
     * @method Grid\Column|Collection updated_at(string $label = null)
     * @method Grid\Column|Collection is_enabled(string $label = null)
     * @method Grid\Column|Collection parent_id(string $label = null)
     * @method Grid\Column|Collection order(string $label = null)
     * @method Grid\Column|Collection icon(string $label = null)
     * @method Grid\Column|Collection uri(string $label = null)
     * @method Grid\Column|Collection extension(string $label = null)
     * @method Grid\Column|Collection permission_id(string $label = null)
     * @method Grid\Column|Collection menu_id(string $label = null)
     * @method Grid\Column|Collection slug(string $label = null)
     * @method Grid\Column|Collection http_method(string $label = null)
     * @method Grid\Column|Collection http_path(string $label = null)
     * @method Grid\Column|Collection role_id(string $label = null)
     * @method Grid\Column|Collection user_id(string $label = null)
     * @method Grid\Column|Collection value(string $label = null)
     * @method Grid\Column|Collection username(string $label = null)
     * @method Grid\Column|Collection password(string $label = null)
     * @method Grid\Column|Collection avatar(string $label = null)
     * @method Grid\Column|Collection remember_token(string $label = null)
     * @method Grid\Column|Collection company(string $label = null)
     * @method Grid\Column|Collection jingka(string $label = null)
     * @method Grid\Column|Collection id_card(string $label = null)
     * @method Grid\Column|Collection phone(string $label = null)
     * @method Grid\Column|Collection status(string $label = null)
     * @method Grid\Column|Collection zhuti(string $label = null)
     * @method Grid\Column|Collection content(string $label = null)
     * @method Grid\Column|Collection day(string $label = null)
     * @method Grid\Column|Collection shijian_id(string $label = null)
     * @method Grid\Column|Collection img(string $label = null)
     * @method Grid\Column|Collection look_num(string $label = null)
     * @method Grid\Column|Collection sort(string $label = null)
     * @method Grid\Column|Collection is_jump(string $label = null)
     * @method Grid\Column|Collection article_id(string $label = null)
     * @method Grid\Column|Collection deleted_at(string $label = null)
     * @method Grid\Column|Collection price(string $label = null)
     * @method Grid\Column|Collection fangshi(string $label = null)
     * @method Grid\Column|Collection code(string $label = null)
     * @method Grid\Column|Collection uuid(string $label = null)
     * @method Grid\Column|Collection connection(string $label = null)
     * @method Grid\Column|Collection queue(string $label = null)
     * @method Grid\Column|Collection payload(string $label = null)
     * @method Grid\Column|Collection exception(string $label = null)
     * @method Grid\Column|Collection failed_at(string $label = null)
     * @method Grid\Column|Collection classify_id(string $label = null)
     * @method Grid\Column|Collection gonghui(string $label = null)
     * @method Grid\Column|Collection danwei(string $label = null)
     * @method Grid\Column|Collection certificate_type(string $label = null)
     * @method Grid\Column|Collection certificate_num(string $label = null)
     * @method Grid\Column|Collection sex(string $label = null)
     * @method Grid\Column|Collection birthday(string $label = null)
     * @method Grid\Column|Collection country(string $label = null)
     * @method Grid\Column|Collection live(string $label = null)
     * @method Grid\Column|Collection employment_status(string $label = null)
     * @method Grid\Column|Collection education(string $label = null)
     * @method Grid\Column|Collection zzmm(string $label = null)
     * @method Grid\Column|Collection occupation_type(string $label = null)
     * @method Grid\Column|Collection images(string $label = null)
     * @method Grid\Column|Collection email(string $label = null)
     * @method Grid\Column|Collection token(string $label = null)
     * @method Grid\Column|Collection tokenable_type(string $label = null)
     * @method Grid\Column|Collection tokenable_id(string $label = null)
     * @method Grid\Column|Collection abilities(string $label = null)
     * @method Grid\Column|Collection last_used_at(string $label = null)
     * @method Grid\Column|Collection alias(string $label = null)
     * @method Grid\Column|Collection start(string $label = null)
     * @method Grid\Column|Collection end(string $label = null)
     * @method Grid\Column|Collection num(string $label = null)
     * @method Grid\Column|Collection province_id(string $label = null)
     * @method Grid\Column|Collection city_id(string $label = null)
     * @method Grid\Column|Collection district_id(string $label = null)
     * @method Grid\Column|Collection address(string $label = null)
     * @method Grid\Column|Collection long(string $label = null)
     * @method Grid\Column|Collection lat(string $label = null)
     * @method Grid\Column|Collection openid(string $label = null)
     * @method Grid\Column|Collection erweima(string $label = null)
     * @method Grid\Column|Collection session_key(string $label = null)
     * @method Grid\Column|Collection api_token(string $label = null)
     * @method Grid\Column|Collection apply_id(string $label = null)
     */
    class Grid {}

    class MiniGrid extends Grid {}

    /**
     * @property Show\Field|Collection id
     * @property Show\Field|Collection name
     * @property Show\Field|Collection type
     * @property Show\Field|Collection version
     * @property Show\Field|Collection detail
     * @property Show\Field|Collection created_at
     * @property Show\Field|Collection updated_at
     * @property Show\Field|Collection is_enabled
     * @property Show\Field|Collection parent_id
     * @property Show\Field|Collection order
     * @property Show\Field|Collection icon
     * @property Show\Field|Collection uri
     * @property Show\Field|Collection extension
     * @property Show\Field|Collection permission_id
     * @property Show\Field|Collection menu_id
     * @property Show\Field|Collection slug
     * @property Show\Field|Collection http_method
     * @property Show\Field|Collection http_path
     * @property Show\Field|Collection role_id
     * @property Show\Field|Collection user_id
     * @property Show\Field|Collection value
     * @property Show\Field|Collection username
     * @property Show\Field|Collection password
     * @property Show\Field|Collection avatar
     * @property Show\Field|Collection remember_token
     * @property Show\Field|Collection company
     * @property Show\Field|Collection jingka
     * @property Show\Field|Collection id_card
     * @property Show\Field|Collection phone
     * @property Show\Field|Collection status
     * @property Show\Field|Collection zhuti
     * @property Show\Field|Collection content
     * @property Show\Field|Collection day
     * @property Show\Field|Collection shijian_id
     * @property Show\Field|Collection img
     * @property Show\Field|Collection look_num
     * @property Show\Field|Collection sort
     * @property Show\Field|Collection is_jump
     * @property Show\Field|Collection article_id
     * @property Show\Field|Collection deleted_at
     * @property Show\Field|Collection price
     * @property Show\Field|Collection fangshi
     * @property Show\Field|Collection code
     * @property Show\Field|Collection uuid
     * @property Show\Field|Collection connection
     * @property Show\Field|Collection queue
     * @property Show\Field|Collection payload
     * @property Show\Field|Collection exception
     * @property Show\Field|Collection failed_at
     * @property Show\Field|Collection classify_id
     * @property Show\Field|Collection gonghui
     * @property Show\Field|Collection danwei
     * @property Show\Field|Collection certificate_type
     * @property Show\Field|Collection certificate_num
     * @property Show\Field|Collection sex
     * @property Show\Field|Collection birthday
     * @property Show\Field|Collection country
     * @property Show\Field|Collection live
     * @property Show\Field|Collection employment_status
     * @property Show\Field|Collection education
     * @property Show\Field|Collection zzmm
     * @property Show\Field|Collection occupation_type
     * @property Show\Field|Collection images
     * @property Show\Field|Collection email
     * @property Show\Field|Collection token
     * @property Show\Field|Collection tokenable_type
     * @property Show\Field|Collection tokenable_id
     * @property Show\Field|Collection abilities
     * @property Show\Field|Collection last_used_at
     * @property Show\Field|Collection alias
     * @property Show\Field|Collection start
     * @property Show\Field|Collection end
     * @property Show\Field|Collection num
     * @property Show\Field|Collection province_id
     * @property Show\Field|Collection city_id
     * @property Show\Field|Collection district_id
     * @property Show\Field|Collection address
     * @property Show\Field|Collection long
     * @property Show\Field|Collection lat
     * @property Show\Field|Collection openid
     * @property Show\Field|Collection erweima
     * @property Show\Field|Collection session_key
     * @property Show\Field|Collection api_token
     * @property Show\Field|Collection apply_id
     *
     * @method Show\Field|Collection id(string $label = null)
     * @method Show\Field|Collection name(string $label = null)
     * @method Show\Field|Collection type(string $label = null)
     * @method Show\Field|Collection version(string $label = null)
     * @method Show\Field|Collection detail(string $label = null)
     * @method Show\Field|Collection created_at(string $label = null)
     * @method Show\Field|Collection updated_at(string $label = null)
     * @method Show\Field|Collection is_enabled(string $label = null)
     * @method Show\Field|Collection parent_id(string $label = null)
     * @method Show\Field|Collection order(string $label = null)
     * @method Show\Field|Collection icon(string $label = null)
     * @method Show\Field|Collection uri(string $label = null)
     * @method Show\Field|Collection extension(string $label = null)
     * @method Show\Field|Collection permission_id(string $label = null)
     * @method Show\Field|Collection menu_id(string $label = null)
     * @method Show\Field|Collection slug(string $label = null)
     * @method Show\Field|Collection http_method(string $label = null)
     * @method Show\Field|Collection http_path(string $label = null)
     * @method Show\Field|Collection role_id(string $label = null)
     * @method Show\Field|Collection user_id(string $label = null)
     * @method Show\Field|Collection value(string $label = null)
     * @method Show\Field|Collection username(string $label = null)
     * @method Show\Field|Collection password(string $label = null)
     * @method Show\Field|Collection avatar(string $label = null)
     * @method Show\Field|Collection remember_token(string $label = null)
     * @method Show\Field|Collection company(string $label = null)
     * @method Show\Field|Collection jingka(string $label = null)
     * @method Show\Field|Collection id_card(string $label = null)
     * @method Show\Field|Collection phone(string $label = null)
     * @method Show\Field|Collection status(string $label = null)
     * @method Show\Field|Collection zhuti(string $label = null)
     * @method Show\Field|Collection content(string $label = null)
     * @method Show\Field|Collection day(string $label = null)
     * @method Show\Field|Collection shijian_id(string $label = null)
     * @method Show\Field|Collection img(string $label = null)
     * @method Show\Field|Collection look_num(string $label = null)
     * @method Show\Field|Collection sort(string $label = null)
     * @method Show\Field|Collection is_jump(string $label = null)
     * @method Show\Field|Collection article_id(string $label = null)
     * @method Show\Field|Collection deleted_at(string $label = null)
     * @method Show\Field|Collection price(string $label = null)
     * @method Show\Field|Collection fangshi(string $label = null)
     * @method Show\Field|Collection code(string $label = null)
     * @method Show\Field|Collection uuid(string $label = null)
     * @method Show\Field|Collection connection(string $label = null)
     * @method Show\Field|Collection queue(string $label = null)
     * @method Show\Field|Collection payload(string $label = null)
     * @method Show\Field|Collection exception(string $label = null)
     * @method Show\Field|Collection failed_at(string $label = null)
     * @method Show\Field|Collection classify_id(string $label = null)
     * @method Show\Field|Collection gonghui(string $label = null)
     * @method Show\Field|Collection danwei(string $label = null)
     * @method Show\Field|Collection certificate_type(string $label = null)
     * @method Show\Field|Collection certificate_num(string $label = null)
     * @method Show\Field|Collection sex(string $label = null)
     * @method Show\Field|Collection birthday(string $label = null)
     * @method Show\Field|Collection country(string $label = null)
     * @method Show\Field|Collection live(string $label = null)
     * @method Show\Field|Collection employment_status(string $label = null)
     * @method Show\Field|Collection education(string $label = null)
     * @method Show\Field|Collection zzmm(string $label = null)
     * @method Show\Field|Collection occupation_type(string $label = null)
     * @method Show\Field|Collection images(string $label = null)
     * @method Show\Field|Collection email(string $label = null)
     * @method Show\Field|Collection token(string $label = null)
     * @method Show\Field|Collection tokenable_type(string $label = null)
     * @method Show\Field|Collection tokenable_id(string $label = null)
     * @method Show\Field|Collection abilities(string $label = null)
     * @method Show\Field|Collection last_used_at(string $label = null)
     * @method Show\Field|Collection alias(string $label = null)
     * @method Show\Field|Collection start(string $label = null)
     * @method Show\Field|Collection end(string $label = null)
     * @method Show\Field|Collection num(string $label = null)
     * @method Show\Field|Collection province_id(string $label = null)
     * @method Show\Field|Collection city_id(string $label = null)
     * @method Show\Field|Collection district_id(string $label = null)
     * @method Show\Field|Collection address(string $label = null)
     * @method Show\Field|Collection long(string $label = null)
     * @method Show\Field|Collection lat(string $label = null)
     * @method Show\Field|Collection openid(string $label = null)
     * @method Show\Field|Collection erweima(string $label = null)
     * @method Show\Field|Collection session_key(string $label = null)
     * @method Show\Field|Collection api_token(string $label = null)
     * @method Show\Field|Collection apply_id(string $label = null)
     */
    class Show {}

    /**
     
     */
    class Form {}

}

namespace Dcat\Admin\Grid {
    /**
     
     */
    class Column {}

    /**
     * @method \Dcat\Admin\Extension\ChinaDistpicker\DistpickerFilter distpicker(...$params)
     */
    class Filter {}
}

namespace Dcat\Admin\Show {
    /**
     
     */
    class Field {}
}
