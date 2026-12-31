package com.mall4j.cloud.api.multishop.feign;

import com.mall4j.cloud.api.multishop.bo.EsShopDetailBO;
import com.mall4j.cloud.api.multishop.vo.ShopDetailVO;
import com.mall4j.cloud.common.feign.FeignInsideAuthConfig;
import com.mall4j.cloud.common.response.ServerResponseEntity;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * @author FrozenWatermelon
 * @date 2020/11/23
 */
@FeignClient(value = "mall4cloud-multishop",contextId = "shopDetail")
public interface ShopDetailFeignClient {


    /**
     * 根据店铺id获取店铺名称
     * @param shopId 店铺id
     * @return 店铺名称
     */
    @GetMapping(value = FeignInsideAuthConfig.FEIGN_INSIDE_URL_PREFIX + "/insider/shopDetail/getShopNameByShopId")
    ServerResponseEntity<String> getShopNameByShopId(@RequestParam("shopId") Long shopId);

    /**
     * 根据店铺id获取店铺信息
     * <p>
     * 返回的 {@link EsShopDetailBO} 中包含店铺营业状态 shopStatus
     * (-1:未开通 0:停业中 1:营业中)，供商品、订单、搜索等下游统一判断店铺是否可售。
     * 店铺不存在或已删除时返回空数据，调用方需按不可售处理。
     * @param shopId 店铺id
     * @return 店铺信息（含营业状态）
     */
    @GetMapping(value = FeignInsideAuthConfig.FEIGN_INSIDE_URL_PREFIX + "/insider/shopDetail/getShopByShopId")
    ServerResponseEntity<EsShopDetailBO> getShopByShopId(@RequestParam("shopId") Long shopId);

    /**
     * 根据店铺id列表， 获取店铺列表信息
     * <p>
     * 返回的 {@link ShopDetailVO} 中包含店铺营业状态 shopStatus
     * (-1:未开通 0:停业中 1:营业中)，供商品、订单、搜索等下游批量判断店铺是否可售。
     * 已删除或不存在的店铺不会出现在返回列表中，调用方需按不可售处理。
     * @param shopIds 店铺id列表
     * @return 店铺列表信息（含营业状态）
     */
    @GetMapping(value = FeignInsideAuthConfig.FEIGN_INSIDE_URL_PREFIX + "/insider/shopDetail/listByShopIds")
    ServerResponseEntity<List<ShopDetailVO>> listByShopIds(@RequestParam("shopIds") List<Long> shopIds);

    /**
     * 获取店铺信息及扩展信息
     * @param shopId 店铺id
     * @return 店铺信息及扩展信息
     */
    @GetMapping(value = FeignInsideAuthConfig.FEIGN_INSIDE_URL_PREFIX + "/insider/shopDetail/getShopExtension")
    ServerResponseEntity<EsShopDetailBO> shopExtensionData(@RequestParam("shopId") Long shopId);

    /**
     * 获取店铺信息及扩展信息
     * @param shopIds 店铺ids
     * @param shopName 店铺名称
     * @return 店铺信息列表
     */
    @GetMapping(value = FeignInsideAuthConfig.FEIGN_INSIDE_URL_PREFIX + "/insider/shopDetail/getShopDetailByShopIdAndShopName")
    ServerResponseEntity<List<ShopDetailVO>> getShopDetailByShopIdAndShopName(@RequestParam("shopIds") List<Long> shopIds,
                                                                              @RequestParam(value = "shopName",defaultValue = "") String shopName);
}
