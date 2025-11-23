<template>
	<view>

	</view>
</template>

<script>
	export default {
		data() {
			return {

			};
		},
		onShow() {
			if (uni.getStorageSync('token') && (uni.getStorageSync('type') || uni.getStorageSync('type') == 0)) {
				if (uni.getStorageSync('type') == 0) {
					this.$nav('/user/index/index', 4)
				} else if (uni.getStorageSync('type') == 2) {
					this.$nav('/salesman/business/business', 4)
				} else {
					this.$nav('/business/coupon/coupon', 4)
				}
				return
			}
		}
	}
</script>

<style lang="scss">

</style>