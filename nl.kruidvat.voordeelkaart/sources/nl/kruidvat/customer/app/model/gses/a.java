package nl.kruidvat.customer.app.model.gses;

import aa0.f;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.product.GSESGroup;
import com.ovolab.asw.consumer2.network.model.product.GSESItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.z;
import x60.o;
import x60.r;

/* JADX INFO: compiled from: GSESScore.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/GSESGroup;", "", "code", "Lnl/kruidvat/customer/app/model/gses/GSESData;", "a", "(Lcom/ovolab/asw/consumer2/network/model/product/GSESGroup;Ljava/lang/String;)Lnl/kruidvat/customer/app/model/gses/GSESData;", "b", "(Lcom/ovolab/asw/consumer2/network/model/product/GSESGroup;Ljava/lang/String;)Ljava/lang/String;", "Lnl/kruidvat/customer/app/model/gses/GSESGeneralGroupInfo;", "e", "(Lcom/ovolab/asw/consumer2/network/model/product/GSESGroup;)Lnl/kruidvat/customer/app/model/gses/GSESGeneralGroupInfo;", "primaryInfoKey", "Lnl/kruidvat/customer/app/model/gses/GSESFootprintInfo;", "d", "(Lcom/ovolab/asw/consumer2/network/model/product/GSESGroup;Ljava/lang/String;)Lnl/kruidvat/customer/app/model/gses/GSESFootprintInfo;", "", "Lnl/kruidvat/customer/app/model/gses/ProductGSESModel;", "f", "(Ljava/util/List;)Lnl/kruidvat/customer/app/model/gses/ProductGSESModel;", "value", "Ll30/s;", "c", "(Ljava/lang/String;)Ll30/s;", "Lx60/o;", "Lx60/o;", "scientificRegex", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f52905a = new o("^[+-]?[0-9]*\\.?[0-9]+[eE][+-]?[0-9]+$");

    private static final GSESData a(GSESGroup gSESGroup, String str) {
        List<GSESItem> gsesDataList;
        Object next;
        if (gSESGroup != null && (gsesDataList = gSESGroup.getGsesDataList()) != null) {
            Iterator<T> it = gsesDataList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((GSESItem) next).getCode(), str)) {
                    break;
                }
            }
            GSESItem gSESItem = (GSESItem) next;
            if (gSESItem != null) {
                return new GSESData(gSESItem.getValue(), gSESItem.getLabel(), gSESItem.getUnit());
            }
        }
        return null;
    }

    private static final String b(GSESGroup gSESGroup, String str) {
        List<GSESItem> gsesDataList;
        Object next;
        if (gSESGroup != null && (gsesDataList = gSESGroup.getGsesDataList()) != null) {
            Iterator<T> it = gsesDataList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(((GSESItem) next).getCode(), str)) {
                    break;
                }
            }
            GSESItem gSESItem = (GSESItem) next;
            if (gSESItem != null) {
                return gSESItem.getValue();
            }
        }
        return null;
    }

    public static final l30.s<String, String> c(String value) {
        s.i(value, "value");
        if (!f52905a.j(r.m1(value).toString())) {
            return null;
        }
        List listP0 = r.P0(value, new String[]{"E"}, false, 0, 6, null);
        return z.a((String) listP0.get(0), (String) listP0.get(1));
    }

    public static final GSESFootprintInfo d(GSESGroup gSESGroup, String primaryInfoKey) {
        String label;
        s.i(gSESGroup, "<this>");
        s.i(primaryInfoKey, "primaryInfoKey");
        GSESData gSESDataA = a(gSESGroup, primaryInfoKey);
        ArrayList arrayList = null;
        String value = gSESDataA != null ? gSESDataA.getValue() : null;
        GSESData gSESDataA2 = a(gSESGroup, primaryInfoKey);
        String label2 = gSESDataA2 != null ? gSESDataA2.getLabel() : null;
        GSESData gSESDataA3 = a(gSESGroup, primaryInfoKey);
        GSESData gSESData = new GSESData(value, label2, gSESDataA3 != null ? gSESDataA3.getUnit() : null);
        List<GSESItem> gsesDataList = gSESGroup.getGsesDataList();
        if (gsesDataList != null) {
            arrayList = new ArrayList();
            for (Object obj : gsesDataList) {
                GSESItem gSESItem = (GSESItem) obj;
                if (!s.e(gSESItem.getCode(), primaryInfoKey) && (label = gSESItem.getLabel()) != null && label.length() != 0) {
                    arrayList.add(obj);
                }
            }
        }
        return new GSESFootprintInfo(gSESData, arrayList);
    }

    public static final GSESGeneralGroupInfo e(GSESGroup gSESGroup) {
        s.i(gSESGroup, "<this>");
        return new GSESGeneralGroupInfo(GSESScoreEnum.INSTANCE.a(b(gSESGroup, "gsesProductImpactRating")), a(gSESGroup, "gsesProductImpactRatingPerc"), a(gSESGroup, "gsesGPCClassAverage"), a(gSESGroup, "gtinToGPCClassification"), a(gSESGroup, "gsesCradleToGate"));
    }

    public static final ProductGSESModel f(List<GSESGroup> list) {
        s.i(list, "<this>");
        f fVar = f.f1293a;
        String str = fVar.d() ? "kvn" : fVar.c() ? "kvb" : "";
        GSESGroup gSESGroupG = g(list, "gsesGeneralGroup_" + str);
        GSESGeneralGroupInfo gSESGeneralGroupInfoE = gSESGroupG != null ? e(gSESGroupG) : null;
        GSESGroup gSESGroupG2 = g(list, "gsesCircularFootprint_" + str);
        GSESFootprintInfo gSESFootprintInfoD = gSESGroupG2 != null ? d(gSESGroupG2, "gsesCircularFootprint") : null;
        GSESGroup gSESGroupG3 = g(list, "gsesEnvironmentalFootprint_" + str);
        GSESFootprintInfo gSESFootprintInfoD2 = gSESGroupG3 != null ? d(gSESGroupG3, "gsesEnvironmentalFootprint") : null;
        GSESGroup gSESGroupG4 = g(list, "gsesHealthFootprint_" + str);
        return new ProductGSESModel(gSESGeneralGroupInfoE, gSESFootprintInfoD, gSESFootprintInfoD2, gSESGroupG4 != null ? d(gSESGroupG4, "gsesHealthFootprint") : null);
    }

    private static final GSESGroup g(List<GSESGroup> list, String str) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((GSESGroup) next).getCode(), str)) {
                break;
            }
        }
        return (GSESGroup) next;
    }
}
