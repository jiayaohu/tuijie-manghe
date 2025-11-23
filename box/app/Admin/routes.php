<?php

use Illuminate\Routing\Router;
use Illuminate\Support\Facades\Route;
use Dcat\Admin\Admin;

Admin::routes();

Route::group([
    'prefix'     => config('admin.route.prefix'),
    'namespace'  => config('admin.route.namespace'),
    'middleware' => config('admin.route.middleware'),
], function (Router $router) {

    $router->get('/', 'HomeController@index');
    $router->get('/api/region/{level}', 'ApiController@region');
    $router->get('/api/type', 'ApiController@type');
    $router->get('/api/business', 'ApiController@business');
    $router->get('/api/rele', 'ApiController@rele');
    $router->resource('/setting', SettingController::class);
    $router->resource('/banners', BannerController::class);
    $router->resource('/user', UserController::class);
    $router->resource('/type', TypeController::class);
    $router->resource('/commodity', CommodityController::class);
    $router->resource('/blindbox', BlindboxController::class);
    $router->resource('/agreements', AgreementsController::class);
    $router->resource('/shop', ShopController::class);
    $router->resource('/service', ServiceController::class);
    $router->resource('/order', OrderController::class);
    $router->resource('/evaluate', EvaluateController::class);
    $router->resource('/business', BusinessController::class);
    $router->resource('/commission', CommissionController::class);
    $router->resource('/box', BoxController::class);
    $router->resource('/lottery', LotteryController::class);
    $router->resource('/blindgift', BlindgiftController::class);
    $router->resource('/usergift', UsergiftController::class);
});
