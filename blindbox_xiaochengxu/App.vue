<script>
	export default {
		data() {
			return {
				scene: '',
			}
		},

		onLaunch: function(options) {
			let that = this
			if (options.query.scene) {
				this.scene = options.query.scene
				console.log(options.query.scene, 'options.scene');
			}
			// wx.getSetting({
			// 	success(res) {
			// 		console.log(res.authSetting, '123123213')
			// 		if (scope.userLocation = false) {

			// 		}

			// 	}
			// })
		


			if (uni.getStorageSync('token') && (uni.getStorageSync('type') || uni.getStorageSync('type') == 0)) {
				if (uni.getStorageSync('type') == 0) {
					if (this.$route.path == '/user/index/index') return
					that.$nav('/user/index/index', 4)
				} else if (uni.getStorageSync('type') == 2) {
					that.$nav('/salesman/business/business', 4)
				} else {
					console.log('我走这里了');
					that.$nav('/business/coupon/coupon', 4)
				}
				return
			}
			uni.login({
				provider: 'weixin', //使用微信登录
				onlyAuthorize: true,
				success: function(loginRes) {
					console.log(loginRes, '12j90we89qwudr890qweud89qweu');
					that.$http(that.$api.user.login, {
						code: loginRes.code,
						recId: that.scene
					}).then(res => {
						console.log('你为啥不存初',res);
						// uni.setStorageSync('token', 0)
						uni.setStorageSync('token', res.data.token)

						that.$http(that.$api.user.userDetail, {}).then(res1 => {
							uni.setStorageSync('type', 0)
							if (uni.getStorageSync('type') == 0) {
								that.$nav('/user/index/index', 4)
							} else if (uni.getStorageSync('type') == 2) {
								that.$nav('/salesman/business/business', 4)
							} else {
								that.$nav('/business/coupon/coupon', 4)
							}
						})
					}).catch(err => {
						this.$toast('登录失败', err)
					})
				}
			});
			console.log('App onLaunch')
		},
		onShow: function() {

		},
		onHide: function() {
			console.log('App Hide')
		}

	}
	// 判断手机号是否绑定
</script>


<style lang="scss">
	/*每个页面公共css */
	// @import "@/uni_modules/uview-plus/index.scss";
	@import "@/uni_modules/uview-plus/index.scss";
	@import "@/static/css/flex.scss";

	.phonebox {
		padding: 24rpx;
	}
</style>