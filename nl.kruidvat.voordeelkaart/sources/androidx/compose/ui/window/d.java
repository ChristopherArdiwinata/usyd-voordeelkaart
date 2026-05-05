package androidx.compose.ui.window;

import java.util.ArrayList;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import l30.j0;

/* JADX INFO: compiled from: AndroidPopup.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;"}, k = 3, mv = {2, 0, 0})
public final class d implements InterfaceC2455v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5199a = new d();

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f5201b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC2444s1 abstractC2444s1) {
            super(1);
            this.f5201b = abstractC2444s1;
        }

        public final void a(AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.M(aVar, this.f5201b, 0, 0, 0.0f, 4, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<AbstractC2444s1> f5202b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends AbstractC2444s1> list) {
            super(1);
            this.f5202b = list;
        }

        public final void a(AbstractC2444s1.a aVar) {
            int iP = kotlin.collections.u.p(this.f5202b);
            if (iP < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                AbstractC2444s1.a aVar2 = aVar;
                AbstractC2444s1.a.M(aVar2, this.f5202b.get(i11), 0, 0, 0.0f, 4, null);
                if (i11 == iP) {
                    return;
                }
                i11++;
                aVar = aVar2;
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }
    }

    @Override // kotlin.InterfaceC2455v0
    public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
        int size = list.size();
        if (size == 0) {
            return InterfaceC2461x0.U1(interfaceC2461x0, 0, 0, null, a.f5200b, 4, null);
        }
        if (size == 1) {
            AbstractC2444s1 abstractC2444s1N0 = list.get(0).n0(j11);
            return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new b(abstractC2444s1N0), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i11 = 0; i11 < size2; i11++) {
            AbstractC2444s1 abstractC2444s1N02 = list.get(i11).n0(j11);
            iMax = Math.max(iMax, abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
            iMax2 = Math.max(iMax2, abstractC2444s1N02.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
            arrayList.add(abstractC2444s1N02);
        }
        return InterfaceC2461x0.U1(interfaceC2461x0, iMax, iMax2, null, new c(arrayList), 4, null);
    }

    /* JADX INFO: compiled from: AndroidPopup.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5200b = new a();

        public a() {
            super(1);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return j0.f45804a;
        }

        public final void a(AbstractC2444s1.a aVar) {
        }
    }
}
