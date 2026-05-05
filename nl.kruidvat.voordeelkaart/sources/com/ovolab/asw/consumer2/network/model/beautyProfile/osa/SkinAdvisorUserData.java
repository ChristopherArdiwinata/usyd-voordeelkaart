package com.ovolab.asw.consumer2.network.model.beautyProfile.osa;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SkinAdvisorUserData.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jc\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/SkinAdvisorUserData;", "", "activeFilters", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/ActiveFilters;", "activePage", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/ActivePage;", "activePriceGroup", "", "activeRoutine", "activeSelections", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/ActiveSelections;", "cvData", "", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/CvData;", "products", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/Products;", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/ActiveFilters;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/ActivePage;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/ActiveSelections;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/Products;)V", "getActiveFilters", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/ActiveFilters;", "getActivePage", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/ActivePage;", "getActivePriceGroup", "()Ljava/lang/String;", "getActiveRoutine", "getActiveSelections", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/ActiveSelections;", "getCvData", "()Ljava/util/List;", "getProducts", "()Lcom/ovolab/asw/consumer2/network/model/beautyProfile/osa/Products;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class SkinAdvisorUserData {
    private final ActiveFilters activeFilters;
    private final ActivePage activePage;
    private final String activePriceGroup;
    private final String activeRoutine;
    private final ActiveSelections activeSelections;
    private final List<CvData> cvData;
    private final Products products;

    public SkinAdvisorUserData(ActiveFilters activeFilters, ActivePage activePage, String str, String str2, ActiveSelections activeSelections, List<CvData> list, Products products) {
        this.activeFilters = activeFilters;
        this.activePage = activePage;
        this.activePriceGroup = str;
        this.activeRoutine = str2;
        this.activeSelections = activeSelections;
        this.cvData = list;
        this.products = products;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SkinAdvisorUserData copy$default(SkinAdvisorUserData skinAdvisorUserData, ActiveFilters activeFilters, ActivePage activePage, String str, String str2, ActiveSelections activeSelections, List list, Products products, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            activeFilters = skinAdvisorUserData.activeFilters;
        }
        if ((i11 & 2) != 0) {
            activePage = skinAdvisorUserData.activePage;
        }
        if ((i11 & 4) != 0) {
            str = skinAdvisorUserData.activePriceGroup;
        }
        if ((i11 & 8) != 0) {
            str2 = skinAdvisorUserData.activeRoutine;
        }
        if ((i11 & 16) != 0) {
            activeSelections = skinAdvisorUserData.activeSelections;
        }
        if ((i11 & 32) != 0) {
            list = skinAdvisorUserData.cvData;
        }
        if ((i11 & 64) != 0) {
            products = skinAdvisorUserData.products;
        }
        List list2 = list;
        Products products2 = products;
        ActiveSelections activeSelections2 = activeSelections;
        String str3 = str;
        return skinAdvisorUserData.copy(activeFilters, activePage, str3, str2, activeSelections2, list2, products2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ActiveFilters getActiveFilters() {
        return this.activeFilters;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ActivePage getActivePage() {
        return this.activePage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getActivePriceGroup() {
        return this.activePriceGroup;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getActiveRoutine() {
        return this.activeRoutine;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ActiveSelections getActiveSelections() {
        return this.activeSelections;
    }

    public final List<CvData> component6() {
        return this.cvData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Products getProducts() {
        return this.products;
    }

    public final SkinAdvisorUserData copy(ActiveFilters activeFilters, ActivePage activePage, String activePriceGroup, String activeRoutine, ActiveSelections activeSelections, List<CvData> cvData, Products products) {
        return new SkinAdvisorUserData(activeFilters, activePage, activePriceGroup, activeRoutine, activeSelections, cvData, products);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkinAdvisorUserData)) {
            return false;
        }
        SkinAdvisorUserData skinAdvisorUserData = (SkinAdvisorUserData) other;
        return s.e(this.activeFilters, skinAdvisorUserData.activeFilters) && s.e(this.activePage, skinAdvisorUserData.activePage) && s.e(this.activePriceGroup, skinAdvisorUserData.activePriceGroup) && s.e(this.activeRoutine, skinAdvisorUserData.activeRoutine) && s.e(this.activeSelections, skinAdvisorUserData.activeSelections) && s.e(this.cvData, skinAdvisorUserData.cvData) && s.e(this.products, skinAdvisorUserData.products);
    }

    public final ActiveFilters getActiveFilters() {
        return this.activeFilters;
    }

    public final ActivePage getActivePage() {
        return this.activePage;
    }

    public final String getActivePriceGroup() {
        return this.activePriceGroup;
    }

    public final String getActiveRoutine() {
        return this.activeRoutine;
    }

    public final ActiveSelections getActiveSelections() {
        return this.activeSelections;
    }

    public final List<CvData> getCvData() {
        return this.cvData;
    }

    public final Products getProducts() {
        return this.products;
    }

    public int hashCode() {
        ActiveFilters activeFilters = this.activeFilters;
        int iHashCode = (activeFilters == null ? 0 : activeFilters.hashCode()) * 31;
        ActivePage activePage = this.activePage;
        int iHashCode2 = (iHashCode + (activePage == null ? 0 : activePage.hashCode())) * 31;
        String str = this.activePriceGroup;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.activeRoutine;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ActiveSelections activeSelections = this.activeSelections;
        int iHashCode5 = (iHashCode4 + (activeSelections == null ? 0 : activeSelections.hashCode())) * 31;
        List<CvData> list = this.cvData;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Products products = this.products;
        return iHashCode6 + (products != null ? products.hashCode() : 0);
    }

    public String toString() {
        return "SkinAdvisorUserData(activeFilters=" + this.activeFilters + ", activePage=" + this.activePage + ", activePriceGroup=" + this.activePriceGroup + ", activeRoutine=" + this.activeRoutine + ", activeSelections=" + this.activeSelections + ", cvData=" + this.cvData + ", products=" + this.products + ')';
    }
}
