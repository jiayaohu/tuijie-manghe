import App from './App'
// import uviewPlus from '@/uni_modules/uview-plus'
import uviewPlus from '@/uni_modules/uview-plus'
// #ifndef VUE3
import Vue from 'vue'
Vue.config.productionTip = false; //设置为 false ，可以阻止 vue 在启动时生成生产提示
App.mpType = 'app'
const app = new Vue({
	...App
})
app.$mount()
// #endif

// #ifdef VUE3
import {
	createSSRApp
} from 'vue'
import {
	toast,
	nav,
	isEmpty,
	formatFloat,
	checkMobile,
	mailbox,
	add,
	validateIdCard,
	phoennumber
} from '@/api/functions.js'
import {
	api,
	rootUrl
} from '@/api/api.js' // API 链接
import _function from 'uview-plus/libs/function';
import {
	https
} from '@/api/http.js' // 请求方式中间件
// import navigationBar from '@/components/navigationBar.vue'
// import publicContext from '@/components/publicContext.vue'
export function createApp() {

	const app = createSSRApp(App)
	// app.component('navigationBar', navigationBar);
	// app.component('publicContext', publicContext);
	app.config.globalProperties.$toast = toast;
	app.config.globalProperties.$nav = nav;
	app.config.globalProperties.$add = add;
	app.config.globalProperties.$checkMobile = checkMobile;
	app.config.globalProperties.$mailbox = mailbox;
	app.config.globalProperties.$validateIdCard = validateIdCard;
	app.config.globalProperties.$isEmpty = isEmpty;
	app.config.globalProperties.$formatFloat = formatFloat;
	app.config.globalProperties.$api = api;
	app.config.globalProperties.$rootUrl = rootUrl;
	app.config.globalProperties.$phoennumber = phoennumber;
	app.config.globalProperties.$http = https;
	app.config.globalProperties.$_function = _function;
	app.config.globalProperties.$imgUrl = 'https://blindboxobs.obs.cn-north-4.myhuaweicloud.com/images/';
	app.config.globalProperties.$imgRoute = 'https://blindboxobs.obs.cn-north-4.myhuaweicloud.com/';
	// app.use(uviewPlus)
	app.use(uviewPlus)
	return {
		app
	}
}
// #endif