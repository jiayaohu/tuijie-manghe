// export const rootUrl="https://jinglao.test03.qcw800.com";
const baseUrls = {
	// develop: 'http://192.168.51.66:12104',
	// develop:'https://blindbox.test03.qcw800.com',
	develop: 'https://tjmh.tuijiemingpian.net/box',
	// local: 'http://192.168.51.88:12104', //测试
	release: 'https://tjmh.tuijiemingpian.net/box', //正式
	// trial: 'https://blindbox.test03.qcw800.com/box' //体验
	trial: 'https://tjmh.tuijiemingpian.net/box' //体验
}
const env = __wxConfig.envVersion;
export const rootUrl = `${baseUrls[env]}`
// export const rootUrl = "blindbox.test03.qcw800.com.conf";
export const baseUrl = rootUrl + "/api/";
export const api = {
	/** 公共 ↓ **/
	// 协议接口
	common: {
		config: {
			url: baseUrl + "config/",
			method: "GET"
		},
		// 上传
		upload: {
			url: baseUrl + "common/upload",
			method: "POST"
		},
	},
	/** 用户 ↓ **/
	user: {
		// 登录
		login: {
			url: baseUrl + "login",
			method: "GET",
		},
		userDetail: {
			url: baseUrl + "userDetail",
			method: "GET",
		},
		boxlist: {
			url: baseUrl + "box/list",
			method: "GET",
		},
		box: {
			url: baseUrl + "box",
			method: "GET",
		},
		address:{
			url:baseUrl+"address",
			method:"POST"
		},
		addressPUT:{
			url:baseUrl+"address",
			method:"PUT"
		},
		addressDELETE:{
			url:baseUrl+"address",
			method:"DELETE"
		},
		addresslist:{
			url:baseUrl+"address/list",
			method:"GET"
		},
		giftlist:{
			url:baseUrl+"gift/list",
			method:"GET"
		},
		goftlqGift:{
			url:baseUrl+"gift/lqGift",
			method:"POST"
		},
		usergift:{
			url:baseUrl+"user/gift/list",
			method:"GET"
		},
		usergiftdetail:{
			url:baseUrl+"user/gift",
			method:"GET"
		},
		lotteryGift:{
			url:baseUrl+"gift/lotteryGift",
			method:"GET"
		},
		
		
	},
	// 首页
	yonghu: {
		// 首页商品列表
		products: {
			url: baseUrl + "homepage/products",
			method: "GET"
		},
		// 是否有盲盒
		sendList: {
			url: baseUrl + "home/sendList",
			method: "GET"
		},
		// 轮播图
		bannerList: {
			url: baseUrl + "home/bannerList",
			method: "GET"
		},
		// 入驻商家滚动条
		bussList: {
			url: baseUrl + "home/bussList",
			method: "GET"
		},
		// 切换角色
		handoff: {
			url: baseUrl + "handoff",
			method: "PUT"
		},

		// 分类列表
		typeList: {
			url: baseUrl + "home/typeList",
			method: "GET"
		},
		// 商品列表
		type_list: {
			url: baseUrl + "home/type/list",
			method: "GET"
		},
		// 卡卷详情
		commodity: {
			url: baseUrl + "commodity",
			method: "GET"
		},
		// 我的卡卷详情
		commodity1: {
			url: baseUrl + "commUsers/getInfo",
			method: "GET"
		},
		// 店铺详情
		businessgetInfo: {
			url: baseUrl + "business/getInfo",
			method: "GET"
		},
		// 修改用户信息
		user: {
			url: baseUrl + "user",
			method: "PUT"
		},
		// 我的盲盒列表
		commUserslist: {
			url: baseUrl + "commUsers/list",
			method: "GET"
		},
		// 邀请记录
		inviterlist: {
			url: baseUrl + "inviter/list",
			method: "GET"
		},
		// 海报
		posterspostersList: {
			url: baseUrl + "posters/postersList",
			method: "GET"
		},
		// // 二维码 
		// getCode: {
		// 	url: baseUrl + "posters/getCode",
		// 	method: "GET"
		// },
		// 购买卷
		payKq: {
			url: baseUrl + "commodity/payKq",
			method: "POST"
		},
		// 我的收藏
		collectlist: {
			url: baseUrl + "collect/list",
			method: "GET"
		},
		// 收藏
		collect: {
			url: baseUrl + "collect",
			method: "POST"
		},
		// 取消收藏
		collectdel: {
			url: baseUrl + "collect",
			method: "DELETE"
		},
		// 退卡卷
		commodityrefund: {
			url: baseUrl + "commodity/refund",
			method: "POST"
		},
		//获取二维码
		commoditygetCode: {
			url: baseUrl + "commodity/getCode",
			method: "GET"
		},
		// 核销二维码
		verifyCode: {
			url: baseUrl + "commodity/verifyCode/",
			method: "GET"
		},
		// 转赠盲盒
		transfer: {
			url: baseUrl + "commUsers/transfer",
			method: "POST"
		},
		// 用户评分
		commUsers: {
			url: baseUrl + "commUsers",
			method: "PUT"
		},
		// 核销结果
		exchange: {
			url: baseUrl + "commodity/exchange",
			method: "GET"
		},
		// 卡卷接收
		harvest: {
			url: baseUrl + "commUsers/harvest",
			method: "POST"
		},
		// 抽盲盒
		lottery: {
			url: baseUrl + "commodity/lottery",
			method: "GET"
		},
		payMh: {
			url: baseUrl + "commodity/payMh",
			method: "POST"
		},
		// 获取商圈
		shopList: {
			url: baseUrl + "shop/shopList",
			method: "GET"
		},
		// 获取地理位置
		citygetCode: {
			url: baseUrl + "city/getCode",
			method: "GET"
		},


	},
	// 业务员
	business: {
		// 新增商家
		addbusiness: {
			url: baseUrl + "business",
			method: "POST"
		},
		// 新开账号
		newAccount: {
			url: baseUrl + "user",
			method: "POST"
		},
		// 新开账号列表
		newAccountList: {
			url: baseUrl + "user/list",
			method: "GET"
		},
		// 修改账号状态
		editUser: {
			url: baseUrl + "user",
			method: "PUT"
		},
		// 统计
		salesman: {
			url: baseUrl + "statistics/salesman",
			method: "GET"
		},
		// 商家列表
		businessList: {
			url: baseUrl + "business/list",
			method: "GET"
		},
		// 商家详情
		businessDetail: {
			url: baseUrl + "business",
			method: "GET"
		},
		// 协议api/protocol/4
		protocol: {
			url: baseUrl + "protocol",
			method: "GET"
		},
		// 收益列表
		getUserPurse: {
			url: baseUrl + "purse/getUserPurse",
			method: "GET"
		},
		// 申请提现
		withdrawals: {
			url: baseUrl + "purse/withdrawals",
			method: "POST"
		},
		// 商家端-卡券/盲盒列表
		commodityList: {
			url: baseUrl + "commodity/list",
			method: "GET"
		},
		// 商家端-卡券/盲盒修改
		commodityEdit: {
			url: baseUrl + "commodity",
			method: "PUT"
		},
		// 商家端-卡券/盲盒删除
		commodityDel: {
			url: baseUrl + "commodity",
			method: "DELETE"
		},
		// 普通用户-已兑/未兑列表
		commUsersList: {
			url: baseUrl + "commUsers/list",
			method: "GET"
		},
		// 商家端-上新
		commodity: {
			url: baseUrl + "commodity",
			method: "POST"
		},
		// 分类列表
		typeList: {
			url: baseUrl + "home/typeList",
			method: "GET"
		},
		// 评价-卡券
		getComment: {
			url: baseUrl + "commodity/getComment",
			method: "GET"
		},
		// 商家资料
		submitBusiness: {
			url: baseUrl + "business",
			method: "PUT"
		},
		// 商家资料详情
		getbusinessDetail: {
			url: baseUrl + "business/getInfo",
			method: "GET"
		},
		// 商家端-卡券/盲盒已兑、已开
		commUsersUserList: {
			url: baseUrl + "commUsers/userList",
			method: "GET"
		},
		// 商家端-已验券列表
		finishList: {
			url: baseUrl + "commUsers/finishList",
			method: "GET"
		},
		// 商家-充值
		recharge: {
			url: baseUrl + "purse/recharge",
			method: "POST"
		},
		// 获取商圈
		getShopList: {
			url: baseUrl + "shop/shopList",
			method: "GET"
		},
		// 退款commodity/mhRefund
		mhRefund: {
			url: baseUrl + "commodity/mhRefund",
			method: "GET"
		},
		// 盲盒单价
		boxPrice:{
			// /api/setting/11
			url: baseUrl + "setting",
			method: "GET"
		}
	}

}