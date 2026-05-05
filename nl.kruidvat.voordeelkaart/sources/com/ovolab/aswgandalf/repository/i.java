package com.ovolab.aswgandalf.repository;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ovolab.asw.consumer2.network.network.CustomRuntimeTypeAdapterFactory;
import com.ovolab.aswgandalf.model.GandalfAccountPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfBannerBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfBeautyProfileComponent;
import com.ovolab.aswgandalf.model.GandalfBlocksGridComponent;
import com.ovolab.aswgandalf.model.GandalfBlogInspirationComponent;
import com.ovolab.aswgandalf.model.GandalfBrandCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfBuyAgainComponent;
import com.ovolab.aswgandalf.model.GandalfCMSImageComponent;
import com.ovolab.aswgandalf.model.GandalfCMSLinkComponent;
import com.ovolab.aswgandalf.model.GandalfCMSParagraphComponent;
import com.ovolab.aswgandalf.model.GandalfCMSSuperDealComponent;
import com.ovolab.aswgandalf.model.GandalfCMSSuperDealContainerComponent;
import com.ovolab.aswgandalf.model.GandalfCategoriesComponent;
import com.ovolab.aswgandalf.model.GandalfCategoryCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfCategoryCarouselItemComponent;
import com.ovolab.aswgandalf.model.GandalfCategoryFeatureComponent;
import com.ovolab.aswgandalf.model.GandalfCollapsibleParagraphComponent;
import com.ovolab.aswgandalf.model.GandalfCollapsingTextComponent;
import com.ovolab.aswgandalf.model.GandalfColoredBannerCarouselItemComponent;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.model.GandalfCountdownComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsBodyComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsHeaderComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsInfoComponent;
import com.ovolab.aswgandalf.model.GandalfDigitalSavingsOverviewComponent;
import com.ovolab.aswgandalf.model.GandalfDotVuComponent;
import com.ovolab.aswgandalf.model.GandalfEnhancedProductBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedBannerCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedBrandsCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedImageCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfExtendedProductCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfFeaturedComponent;
import com.ovolab.aswgandalf.model.GandalfFragranceFinderComponent;
import com.ovolab.aswgandalf.model.GandalfGeneralContainerComponent;
import com.ovolab.aswgandalf.model.GandalfGeneralTabComponent;
import com.ovolab.aswgandalf.model.GandalfGridLayoutComponent;
import com.ovolab.aswgandalf.model.GandalfHairColoringComponent;
import com.ovolab.aswgandalf.model.GandalfHarmochromiaComponent;
import com.ovolab.aswgandalf.model.GandalfImageCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfImageTextBannerComponent;
import com.ovolab.aswgandalf.model.GandalfInsiderComponent;
import com.ovolab.aswgandalf.model.GandalfLastOrderComponent;
import com.ovolab.aswgandalf.model.GandalfLoyaltyComponent;
import com.ovolab.aswgandalf.model.GandalfMainBannerComponent;
import com.ovolab.aswgandalf.model.GandalfModifaceComponent;
import com.ovolab.aswgandalf.model.GandalfNavigationTabWithProductCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfNavigationTabWithPromoBannersComponent;
import com.ovolab.aswgandalf.model.GandalfNestedBannerComponent;
import com.ovolab.aswgandalf.model.GandalfNestedTabComponent;
import com.ovolab.aswgandalf.model.GandalfOfferContainerComponent;
import com.ovolab.aswgandalf.model.GandalfPersonalOffersComponent;
import com.ovolab.aswgandalf.model.GandalfProductBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfProductCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfProductGridComponent;
import com.ovolab.aswgandalf.model.GandalfProductOfDayComponent;
import com.ovolab.aswgandalf.model.GandalfProductRecallComponent;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import com.ovolab.aswgandalf.model.GandalfPromoResponsiveBannerComponent;
import com.ovolab.aswgandalf.model.GandalfQuickLinksComponent;
import com.ovolab.aswgandalf.model.GandalfSeoComponent;
import com.ovolab.aswgandalf.model.GandalfServicesComponent;
import com.ovolab.aswgandalf.model.GandalfSocialComponent;
import com.ovolab.aswgandalf.model.GandalfStoreLocatorComponent;
import com.ovolab.aswgandalf.model.GandalfStorePlusComponent;
import com.ovolab.aswgandalf.model.GandalfTextComponent;
import com.ovolab.aswgandalf.model.GandalfTextWithTitleComponent;
import com.ovolab.aswgandalf.model.GandalfTitleComponent;
import com.ovolab.aswgandalf.model.GandalfTopCategoriesComponent;
import com.ovolab.aswgandalf.model.GandalfTopImageCarouselComponent;
import com.ovolab.aswgandalf.model.GandalfTopProductsComponent;
import com.ovolab.aswgandalf.model.GandalfVideoComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import l30.s;
import vy.GandalfColoredBannerCarouselComponent;

/* JADX INFO: compiled from: UtilsExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a3\u0010\n\u001a\u00020\t2$\b\u0002\u0010\b\u001a\u001e\u0012\u0018\u0012\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/ovolab/aswgandalf/repository/h;", "c", "()Lcom/ovolab/aswgandalf/repository/h;", "", "Ll30/s;", "Ljava/lang/Class;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "customComponents", "Lcom/ovolab/aswgandalf/repository/d;", "a", "(Ljava/util/List;)Lcom/ovolab/aswgandalf/repository/d;", "Lcom/ovolab/asw/consumer2/network/network/CustomRuntimeTypeAdapterFactory;", "Lcom/ovolab/asw/consumer2/network/network/CustomRuntimeTypeAdapterFactory;", "gandalfTypeCodeAdapterFactory", "aswgandalf_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CustomRuntimeTypeAdapterFactory<GandalfComponent> f21518a = CustomRuntimeTypeAdapterFactory.INSTANCE.of(GandalfComponent.class, "typeCode", true).registerSubtype(GandalfBrandCarouselComponent.class, "BrandCarouselComponent").registerSubtype(GandalfTopImageCarouselComponent.class, "GandalfTopImageCarouselComponent").registerSubtype(GandalfLoyaltyComponent.class, "GandalfLoyaltyComponent").registerSubtype(GandalfCategoriesComponent.class, "CategoriesComponent").registerSubtype(GandalfServicesComponent.class, "ServicesComponent").registerSubtype(GandalfImageCarouselComponent.class, "GandalfImageCarouselComponent").registerSubtype(GandalfExtendedImageCarouselComponent.class, "ExtendedImageCarousel").registerSubtype(GandalfPromoBannerComponent.class, "PromoBannerComponent").registerSubtype(GandalfProductCarouselComponent.class, "ProductCarouselComponent").registerSubtype(GandalfCategoryFeatureComponent.class, "CategoryFeatureComponent").registerSubtype(GandalfGeneralContainerComponent.class, "GeneralContainerComponent").registerSubtype(GandalfPromoResponsiveBannerComponent.class, "PromoResponsiveBannerComponent").registerSubtype(GandalfBlogInspirationComponent.class, "BlogInspirationComponent").registerSubtype(GandalfCategoryCarouselComponent.class, "CategoryCarouselComponent").registerSubtype(GandalfCategoryCarouselItemComponent.class, "CategoryCarouselItemComponent").registerSubtype(GandalfTopProductsComponent.class, "TopProductsComponent").registerSubtype(GandalfProductOfDayComponent.class, "GandalfProductOfDayComponent").registerSubtype(GandalfHarmochromiaComponent.class, "HarmochromiaComponent").registerSubtype(GandalfGridLayoutComponent.class, "GridLayoutComponent").registerSubtype(GandalfBlocksGridComponent.class, "BlocksGridComponent").registerSubtype(GandalfBannerBlockSlotComponent.class, "BannerBlockSlotComponent").registerSubtype(GandalfProductBlockSlotComponent.class, "ProductBlockSlotComponent").registerSubtype(GandalfEnhancedProductBlockSlotComponent.class, "EnhancedProductBlockSlotComponent").registerSubtype(GandalfSocialComponent.class, "SocialComponent").registerSubtype(GandalfCMSParagraphComponent.class, "CMSParagraphComponent").registerSubtype(GandalfModifaceComponent.class, "ModifaceComponent").registerSubtype(GandalfHairColoringComponent.class, "HairColoringComponent").registerSubtype(GandalfImageTextBannerComponent.class, "ImageTextBannerComponent").registerSubtype(GandalfTextComponent.class, "TextComponent").registerSubtype(GandalfLastOrderComponent.class, "GandalfLastOrderComponent").registerSubtype(GandalfStoreLocatorComponent.class, "GandalfStoreLocatorComponent").registerSubtype(GandalfQuickLinksComponent.class, "QuickLinksComponent").registerSubtype(GandalfGeneralTabComponent.class, "GeneralTabComponent").registerSubtype(GandalfNavigationTabWithPromoBannersComponent.class, "NavigationTabWithPromoBannersComponent").registerSubtype(GandalfNavigationTabWithProductCarouselComponent.class, "NavigationTabWithProductCarouselComponent").registerSubtype(GandalfExtendedBrandsCarouselComponent.class, "GandalfExtendedBrandsCarouselComponent").registerSubtype(GandalfExtendedBannerCarouselComponent.class, "GandalfExtendedBannerCarouselComponent").registerSubtype(GandalfTopCategoriesComponent.class, "GandalfTopCategoriesComponent").registerSubtype(GandalfFeaturedComponent.class, "FeaturedComponent").registerSubtype(GandalfInsiderComponent.class, "InsiderComponent").registerSubtype(GandalfCountdownComponent.class, "CountdownComponent").registerSubtype(GandalfCMSLinkComponent.class, "CMSLinkComponent").registerSubtype(GandalfProductRecallComponent.class, "ProductRecallComponent").registerSubtype(GandalfBuyAgainComponent.class, "BuyAgainComponent").registerSubtype(GandalfBeautyProfileComponent.class, "BeautyProfileComponent").registerSubtype(GandalfTitleComponent.class, "TitleComponent").registerSubtype(GandalfMainBannerComponent.class, "MainBannerComponent").registerSubtype(GandalfColoredBannerCarouselItemComponent.class, "ColoredBannerCarouselItemComponent").registerSubtype(GandalfColoredBannerCarouselComponent.class, "ColoredBannerCarouselComponent").registerSubtype(GandalfCMSImageComponent.class, "CMSImageComponent").registerSubtype(GandalfPersonalOffersComponent.class, "OfferCategoryComponent").registerSubtype(GandalfOfferContainerComponent.class, "OfferContainerComponent").registerSubtype(GandalfCollapsingTextComponent.class, "CollapsingTextComponent").registerSubtype(GandalfNestedTabComponent.class, "NestedTabComponent").registerSubtype(GandalfNestedBannerComponent.class, "NestedBannerComponent").registerSubtype(GandalfCMSSuperDealContainerComponent.class, "SuperdealComponentContainer").registerSubtype(GandalfCMSSuperDealComponent.class, "SuperdealComponent").registerSubtype(GandalfDotVuComponent.class, "DotVuComponent").registerSubtype(GandalfStorePlusComponent.class, "StorePlusComponent").registerSubtype(GandalfDigitalSavingsComponent.class, "DigitalSavingsComponent").registerSubtype(GandalfDigitalSavingsCarouselComponent.class, "DigitalSavingsCarouselComponent").registerSubtype(GandalfDigitalSavingsOverviewComponent.class, "DigitalSavingsOverviewComponent").registerSubtype(GandalfExtendedProductCarouselComponent.class, "ExtendedProductCarouselComponent").registerSubtype(GandalfDigitalSavingsBodyComponent.class, "DigitalSavingsBodyComponent").registerSubtype(GandalfDigitalSavingsHeaderComponent.class, "DigitalSavingsHeaderComponent").registerSubtype(GandalfDigitalSavingsInfoComponent.class, "DigitalSavingsInfoComponent").registerSubtype(GandalfFragranceFinderComponent.class, "FragranceFinderComponent").registerSubtype(GandalfVideoComponent.class, "VideoComponent").registerSubtype(GandalfTextWithTitleComponent.class, "TextWithTitleComponent").registerSubtype(GandalfAccountPersonalOffersComponent.class, "AccountPersonalOffersComponent").registerSubtype(GandalfSeoComponent.class, "SeoComponent").registerSubtype(GandalfCollapsibleParagraphComponent.class, "CollapsibleParagraphComponent").registerSubtype(GandalfProductGridComponent.class, "ProductGridComponent");

    public static final GandalfGson a(List<? extends s<? extends Class<? extends GandalfComponent>, String>> list) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        CustomRuntimeTypeAdapterFactory<GandalfComponent> customRuntimeTypeAdapterFactory = f21518a;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                s sVar = (s) it.next();
                customRuntimeTypeAdapterFactory.registerSubtype((Class) sVar.c(), (String) sVar.d());
            }
        }
        Gson gsonCreate = gsonBuilder.registerTypeAdapterFactory(customRuntimeTypeAdapterFactory).create();
        kotlin.jvm.internal.s.h(gsonCreate, "create(...)");
        return new GandalfGson(gsonCreate);
    }

    public static /* synthetic */ GandalfGson b(List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = null;
        }
        return a(list);
    }

    public static final SimpleGson c() {
        Gson gsonCreate = new GsonBuilder().create();
        kotlin.jvm.internal.s.h(gsonCreate, "create(...)");
        return new SimpleGson(gsonCreate);
    }
}
