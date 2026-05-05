package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3294f3;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.i;

/* JADX INFO: renamed from: tb0.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FlexibleTopBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ltb0/h1;", "", "<init>", "()V", "Lv4/r1;", "containerColor", "scrolledContainerColor", "Ltb0/g1;", "a", "(JJLz3/q;II)Ltb0/g1;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3036h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3036h1 f71954a = new C3036h1();

    private C3036h1() {
    }

    public final C3026g1 a(long j11, long j12, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            j11 = C3294f3.f77854a.a(interfaceC3901q, C3294f3.f77855b).getPrimary();
        }
        long j13 = j11;
        if ((i12 & 2) != 0) {
            j12 = C3096n1.p(C3294f3.f77854a.a(interfaceC3901q, C3294f3.f77855b), j13, i.j(4));
        }
        long j14 = j12;
        if (C3804c0.m()) {
            C3804c0.q(-5511346, i11, -1, "nl.kruidvat.customer.app.ui.common.FlexibleTopBarDefaults.topAppBarColors (FlexibleTopBar.kt:238)");
        }
        C3026g1 c3026g1 = new C3026g1(j13, j14, null);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3026g1;
    }
}
