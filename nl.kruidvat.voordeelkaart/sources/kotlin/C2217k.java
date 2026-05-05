package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import l6.s;
import z30.l;

/* JADX INFO: renamed from: h2.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnimatedVisibility.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lh2/k;", "Ll5/v0;", "Lh2/n;", "scope", "<init>", "(Lh2/n;)V", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_HEIGHT, "a", "(Ll5/w;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "i", "d", "j", "Lh2/n;", "getScope", "()Lh2/n;", "", "b", "Z", "getHasLookaheadOccurred", "()Z", "setHasLookaheadOccurred", "(Z)V", "hasLookaheadOccurred", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2217k implements InterfaceC2455v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2226n scope;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean hasLookaheadOccurred;

    /* JADX INFO: renamed from: h2.k$a */
    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<AbstractC2444s1> f33859b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(List<? extends AbstractC2444s1> list) {
            super(1);
            this.f33859b = list;
        }

        public final void a(AbstractC2444s1.a aVar) {
            List<AbstractC2444s1> list = this.f33859b;
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC2444s1.a.C(aVar, list.get(i11), 0, 0, 0.0f, 4, null);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    public C2217k(C2226n c2226n) {
        this.scope = c2226n;
    }

    @Override // kotlin.InterfaceC2455v0
    public int a(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iJ0 = list.get(0).j0(i11);
        int iP = kotlin.collections.u.p(list);
        int i12 = 1;
        if (1 <= iP) {
            while (true) {
                int iJ02 = list.get(i12).j0(i11);
                if (iJ02 > iJ0) {
                    iJ0 = iJ02;
                }
                if (i12 == iP) {
                    break;
                }
                i12++;
            }
        }
        return iJ0;
    }

    @Override // kotlin.InterfaceC2455v0
    public int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iM0 = list.get(0).m0(i11);
        int iP = kotlin.collections.u.p(list);
        int i12 = 1;
        if (1 <= iP) {
            while (true) {
                int iM02 = list.get(i12).m0(i11);
                if (iM02 > iM0) {
                    iM0 = iM02;
                }
                if (i12 == iP) {
                    break;
                }
                i12++;
            }
        }
        return iM0;
    }

    @Override // kotlin.InterfaceC2455v0
    public InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC2444s1 abstractC2444s1N0 = list.get(i11).n0(j11);
            iMax = Math.max(iMax, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
            iMax2 = Math.max(iMax2, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            arrayList.add(abstractC2444s1N0);
        }
        if (interfaceC2461x0.C0()) {
            this.hasLookaheadOccurred = true;
            this.scope.b().setValue(s.b(s.c((4294967295L & ((long) iMax2)) | (((long) iMax) << 32))));
        } else if (!this.hasLookaheadOccurred) {
            this.scope.b().setValue(s.b(s.c((4294967295L & ((long) iMax2)) | (((long) iMax) << 32))));
        }
        return InterfaceC2461x0.U1(interfaceC2461x0, iMax, iMax2, null, new a(arrayList), 4, null);
    }

    @Override // kotlin.InterfaceC2455v0
    public int i(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iW = list.get(0).W(i11);
        int iP = kotlin.collections.u.p(list);
        int i12 = 1;
        if (1 <= iP) {
            while (true) {
                int iW2 = list.get(i12).W(i11);
                if (iW2 > iW) {
                    iW = iW2;
                }
                if (i12 == iP) {
                    break;
                }
                i12++;
            }
        }
        return iW;
    }

    @Override // kotlin.InterfaceC2455v0
    public int j(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iS = list.get(0).s(i11);
        int iP = kotlin.collections.u.p(list);
        int i12 = 1;
        if (1 <= iP) {
            while (true) {
                int iS2 = list.get(i12).s(i11);
                if (iS2 > iS) {
                    iS = iS2;
                }
                if (i12 == iP) {
                    break;
                }
                i12++;
            }
        }
        return iS;
    }
}
