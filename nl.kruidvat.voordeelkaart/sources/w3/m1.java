package w3;

import a5.d;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import v4.SolidColor;
import v4.h4;
import v4.i4;

/* JADX INFO: compiled from: Icons.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lw3/m1;", "", "<init>", "()V", "La5/d;", "b", "La5/d;", "_close", "a", "()La5/d;", "Close", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static a5.d _close;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m1 f82651a = new m1();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f82653c = 8;

    private m1() {
    }

    public final a5.d a() {
        a5.d dVar = _close;
        if (dVar != null) {
            kotlin.jvm.internal.s.f(dVar);
            return dVar;
        }
        d.a aVar = new d.a("Filled.Close", l6.i.j(24.0f), l6.i.j(24.0f), 24.0f, 24.0f, 0L, 0, false, 224, null);
        int iA = a5.o.a();
        SolidColor solidColor = new SolidColor(v4.r1.INSTANCE.a(), null);
        int iA2 = h4.INSTANCE.a();
        int iA3 = i4.INSTANCE.a();
        a5.f fVar = new a5.f();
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
        a5.d dVarF = aVar.c(fVar.c(), (14336 & 2) != 0 ? a5.o.a() : iA, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? a5.o.b() : iA2, (14336 & 512) != 0 ? a5.o.c() : iA3, (14336 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? 4.0f : 1.0f, (14336 & 2048) != 0 ? 0.0f : 0.0f, (14336 & 4096) == 0 ? 0.0f : 1.0f, (14336 & 8192) != 0 ? 0.0f : 0.0f).f();
        _close = dVarF;
        kotlin.jvm.internal.s.f(dVarF);
        return dVarF;
    }
}
