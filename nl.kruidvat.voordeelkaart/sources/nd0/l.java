package nd0;

import com.adyen.threeds2.R;
import ie0.ProductUiState;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProductUiStateUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a+\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00000\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "Lie0/e0;", "", "chunkSize", "a", "(Ljava/util/List;I)Ljava/util/List;", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: compiled from: ProductUiStateUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52432a;

        static {
            int[] iArr = new int[id0.q.values().length];
            try {
                iArr[id0.q.TOP_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f52432a = iArr;
        }
    }

    public static final List<List<ProductUiState>> a(List<ProductUiState> list, int i11) {
        kotlin.jvm.internal.s.i(list, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i12 = 0;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                kotlin.collections.u.x();
            }
            ProductUiState productUiState = (ProductUiState) obj;
            if (a.f52432a[productUiState.getPlpRenderingType().ordinal()] == 1) {
                arrayList.add(productUiState);
                arrayList3.add(kotlin.collections.u.k1(arrayList));
                arrayList = new ArrayList();
            } else {
                if (productUiState.getPlpRenderingType() == id0.q.MID_BANNER) {
                    lk0.a.INSTANCE.a("Mid banner found", new Object[0]);
                }
                if (i12 == list.size() - 1) {
                    arrayList2.add(productUiState);
                    arrayList3.add(kotlin.collections.u.k1(arrayList2));
                    arrayList2 = new ArrayList();
                } else if (arrayList2.size() < i11) {
                    arrayList2.add(productUiState);
                    if (arrayList2.size() == i11) {
                        arrayList3.add(kotlin.collections.u.k1(arrayList2));
                        arrayList2 = new ArrayList();
                    }
                }
            }
            i12 = i13;
        }
        return arrayList3;
    }
}
