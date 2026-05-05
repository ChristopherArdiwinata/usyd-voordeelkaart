package r80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import pc0.p;

/* JADX INFO: compiled from: TabNavigationEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lr80/b;", "Lh80/a;", "Lpc0/p;", "tab", "<init>", "(Lpc0/p;)V", "", "b", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "navigation", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends h80.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String navigation;

    /* JADX INFO: compiled from: TabNavigationEvent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f64823a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.HOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.SEARCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p.CLUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[p.CART.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f64823a = iArr;
        }
    }

    public b(p tab) {
        String str;
        s.i(tab, "tab");
        int i11 = a.f64823a[tab.ordinal()];
        if (i11 == 1) {
            str = "homepage";
        } else if (i11 == 2) {
            str = "promotion";
        } else if (i11 == 3) {
            str = "products";
        } else if (i11 == 4) {
            str = "account";
        } else {
            if (i11 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "cart";
        }
        this.navigation = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getNavigation() {
        return this.navigation;
    }
}
