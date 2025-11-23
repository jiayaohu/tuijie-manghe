<template>
	<view>
	业务端
	</view>
	<tabbar :current="4" />
</template>

<script>
	import tabbar from '/salesman/components/tabbar/tabbar.vue'
	export default {
		components: {
			tabbar
		},
		data() {
			return {
				imgUrl: '',

			};
		}
	}
</script>

<style lang="scss">

</style>