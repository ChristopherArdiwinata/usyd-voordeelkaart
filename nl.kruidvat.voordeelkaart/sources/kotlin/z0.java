package kotlin;

import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import z30.p;

/* JADX INFO: compiled from: CommonContextMenuArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class z0 implements p<InterfaceC3901q, Integer, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d4 f12159a;

    public z0(d4 d4Var) {
        this.f12159a = d4Var;
    }

    public final String a(InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-35972707);
        if (C3804c0.m()) {
            C3804c0.q(-35972707, i11, -1, "androidx.compose.foundation.text.TextItem.<anonymous> (CommonContextMenuArea.kt:190)");
        }
        String strH = this.f12159a.h(interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return strH;
    }

    @Override // z30.p
    public /* bridge */ /* synthetic */ String invoke(InterfaceC3901q interfaceC3901q, Integer num) {
        return a(interfaceC3901q, num.intValue());
    }
}
