package xb;

import android.os.Trace;
import com.adyen.threeds2.R;
import f70.o0;
import kotlin.C3804c0;
import kotlin.C3833g1;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import lc.ImageRequest;
import xb.e;

/* JADX INFO: compiled from: AsyncImagePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ac\u0010\u000e\u001a\u00020\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aQ\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "model", "Lwb/s;", "imageLoader", "Lkotlin/Function1;", "Lxb/e$c;", "transform", "Ll30/j0;", "onState", "Ll5/l;", "contentScale", "Lv4/y2;", "filterQuality", "Lxb/e;", "a", "(Ljava/lang/Object;Lwb/s;Lz30/l;Lz30/l;Ll5/l;ILz3/q;II)Lxb/e;", "Lyb/c;", "state", "b", "(Lyb/c;Lz30/l;Lz30/l;Ll5/l;ILz3/q;I)Lxb/e;", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final e a(Object obj, wb.s sVar, z30.l<? super e.c, ? extends e.c> lVar, z30.l<? super e.c, j0> lVar2, InterfaceC2414l interfaceC2414l, int i11, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        if ((i13 & 4) != 0) {
            lVar = e.INSTANCE.a();
        }
        z30.l<? super e.c, ? extends e.c> lVar3 = lVar;
        if ((i13 & 8) != 0) {
            lVar2 = null;
        }
        z30.l<? super e.c, j0> lVar4 = lVar2;
        if ((i13 & 16) != 0) {
            interfaceC2414l = InterfaceC2414l.INSTANCE.e();
        }
        InterfaceC2414l interfaceC2414l2 = interfaceC2414l;
        if ((i13 & 32) != 0) {
            i11 = x4.f.INSTANCE.b();
        }
        int i14 = i11;
        if (C3804c0.m()) {
            C3804c0.q(1066092719, i12, -1, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:119)");
        }
        e eVarB = b(new yb.c(obj, (c) interfaceC3901q.Q(p.c()), sVar), lVar3, lVar4, interfaceC2414l2, i14, interfaceC3901q, (i12 >> 3) & 65520);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return eVarB;
    }

    private static final e b(yb.c cVar, z30.l<? super e.c, ? extends e.c> lVar, z30.l<? super e.c, j0> lVar2, InterfaceC2414l interfaceC2414l, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        interfaceC3901q.Y(-1242991349);
        if (C3804c0.m()) {
            C3804c0.q(-1242991349, i12, -1, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:134)");
        }
        Trace.beginSection("rememberAsyncImagePainter");
        try {
            ImageRequest imageRequestL = yb.o.l(cVar.getModel(), interfaceC3901q, 0);
            yb.o.v(imageRequestL);
            e.Input input = new e.Input(cVar.getImageLoader(), imageRequestL, cVar.getModelEqualityDelegate());
            Object objE = interfaceC3901q.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new e(input);
                interfaceC3901q.w(objE);
            }
            e eVar = (e) objE;
            Object objE2 = interfaceC3901q.E();
            if (objE2 == companion.a()) {
                objE2 = C3833g1.j(p30.i.f60821a, interfaceC3901q);
                interfaceC3901q.w(objE2);
            }
            eVar.I((o0) objE2);
            eVar.J(lVar);
            eVar.E(lVar2);
            eVar.B(interfaceC2414l);
            eVar.D(i11);
            eVar.G(yb.o.j(interfaceC3901q, 0));
            eVar.K(input);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return eVar;
        } finally {
            Trace.endSection();
        }
    }
}
