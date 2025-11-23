<?php

namespace App\Providers;

use Illuminate\Support\Facades\Storage;
use Illuminate\Support\Facades\Log;
use Illuminate\Support\ServiceProvider;
use League\Flysystem\Filesystem;
use Obs\ObsClient;
use Obs\ObsAdapter;

class ObsServiceProvider extends ServiceProvider
{

    /**
     * Bootstrap the application services.
     *
     * @return void
     */
    public function boot()
    {
        //发布配置文件
        /*
        if (function_exists('config_path')) {
            $this->publishes([
                __DIR__ . '/config/config.php' => config_path('alioss.php'),
            ], 'config');
        }
        */

        Storage::extend('obs', function($app, $config)
        {
            $accessId  = $config['key'];
            $accessKey = $config['secret'];

            $cdnDomain = empty($config['cdn_domain']) ? '' : $config['cdn_domain'];
            $bucket    = $config['bucket'];
            $ssl       = empty($config['ssl_verify']) ? false : $config['ssl_verify']; 
            $isCname   = empty($config['isCName']) ? false : $config['isCName'];
            $debug     = empty($config['debug']) ? false : $config['debug'];

            $endPoint  = $config['endpoint']; // 默认作为外部节点
            $epInternal= $isCname?$cdnDomain:(empty($config['endpoint_internal']) ? $endPoint : $config['endpoint_internal']); // 内部节点
            
            if($debug) Log::debug('OSS config:', $config);
            $client  = new ObsClient([
              'key' => $accessId,
              'secret' => $accessKey,
              'endpoint' => $endPoint,
            ]);

            $adapter = new ObsAdapter($client, $bucket, $endPoint, $ssl, $isCname, $debug, $cdnDomain);
            
            //Log::debug($client);
            $filesystem =  new Filesystem($adapter);
            
            return $filesystem;
        });
    }

    /**
     * Register the application services.
     *
     * @return void
     */
    public function register()
    {
    }

}
