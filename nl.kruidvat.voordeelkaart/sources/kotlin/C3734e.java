package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f40.k;
import java.util.List;
import k4.b;
import k4.v;
import k4.z;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: y2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Ly2/e;", "Ly2/h1;", "", "currentPage", "", "currentPageOffsetFraction", "Lkotlin/Function0;", "updatedPageCount", "<init>", "(IFLz30/a;)V", "Lz3/i2;", i.f21752m, "Lz3/i2;", "G0", "()Lz3/i2;", "setPageCountState", "(Lz3/i2;)V", "pageCountState", "N", "()I", "pageCount", "Q", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3734e extends AbstractC3745h1 {

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final v<C3734e, ?> R = b.b(new p() { // from class: y2.b
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return C3734e.C0((z) obj, (C3734e) obj2);
        }
    }, new l() { // from class: y2.c
        @Override // z30.l
        public final Object invoke(Object obj) {
            return C3734e.D0((List) obj);
        }
    });

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private InterfaceC3848i2<a<Integer>> pageCountState;

    /* JADX INFO: renamed from: y2.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Ly2/e$a;", "", "<init>", "()V", "Lk4/v;", "Ly2/e;", "Saver", "Lk4/v;", "a", "()Lk4/v;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final v<C3734e, ?> a() {
            return C3734e.R;
        }

        private Companion() {
        }
    }

    public C3734e(int i11, float f11, a<Integer> aVar) {
        super(i11, f11);
        this.pageCountState = C3886n5.e(aVar, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List C0(z zVar, C3734e c3734e) {
        return u.q(Integer.valueOf(c3734e.A()), Float.valueOf(k.m(c3734e.B(), -0.5f, 0.5f)), Integer.valueOf(c3734e.N()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C3734e D0(final List list) {
        Object obj = list.get(0);
        s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(1);
        s.g(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new C3734e(iIntValue, ((Float) obj2).floatValue(), new a() { // from class: y2.d
            @Override // z30.a
            public final Object invoke() {
                return Integer.valueOf(C3734e.E0(list));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int E0(List list) {
        Object obj = list.get(2);
        s.g(obj, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) obj).intValue();
    }

    public final InterfaceC3848i2<a<Integer>> G0() {
        return this.pageCountState;
    }

    @Override // kotlin.AbstractC3745h1
    public int N() {
        return this.pageCountState.getValue().invoke().intValue();
    }
}
