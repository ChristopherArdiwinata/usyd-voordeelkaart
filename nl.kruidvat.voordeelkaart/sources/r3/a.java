package r3;

import a5.d;
import a5.f;
import a5.o;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.i;
import q3.a;
import v4.SolidColor;
import v4.h4;
import v4.i4;
import v4.r1;

/* JADX INFO: compiled from: Close.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0006\u001a\u00020\u0000*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0005¨\u0006\u0007"}, d2 = {"La5/d;", "a", "La5/d;", "_close", "Lq3/a$a;", "(Lq3/a$a;)La5/d;", "Close", "material-icons-core_release"}, k = 2, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f64469a;

    public static final d a(a.C0965a c0965a) {
        d dVar = f64469a;
        if (dVar != null) {
            s.f(dVar);
            return dVar;
        }
        d.a aVar = new d.a("Filled.Close", i.j(24.0f), i.j(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int iA = o.a();
        SolidColor solidColor = new SolidColor(r1.INSTANCE.a(), null);
        int iA2 = h4.INSTANCE.a();
        int iA3 = i4.INSTANCE.a();
        f fVar = new f();
        fVar.h(19.0f, 6.41f);
        fVar.f(17.59f, 5.0f);
        fVar.f(12.0f, 10.59f);
        fVar.f(6.41f, 5.0f);
        fVar.f(5.0f, 6.41f);
        fVar.f(10.59f, 12.0f);
        fVar.f(5.0f, 17.59f);
        fVar.f(6.41f, 19.0f);
        fVar.f(12.0f, 13.41f);
        fVar.f(17.59f, 19.0f);
        fVar.f(19.0f, 17.59f);
        fVar.f(13.41f, 12.0f);
        fVar.a();
        d dVarF = aVar.c(fVar.c(), (14336 & 2) != 0 ? o.a() : iA, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? o.b() : iA2, (14336 & 512) != 0 ? o.c() : iA3, (14336 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? 4.0f : 1.0f, (14336 & 2048) != 0 ? 0.0f : 0.0f, (14336 & 4096) == 0 ? 0.0f : 1.0f, (14336 & 8192) != 0 ? 0.0f : 0.0f).f();
        f64469a = dVarF;
        s.f(dVarF);
        return dVarF;
    }
}
