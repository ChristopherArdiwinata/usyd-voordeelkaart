package v4;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;

/* JADX INFO: compiled from: GraphicsLayerModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a¿\u0001\u0010\u0019\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aÕ\u0001\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a'\u0010%\u001a\u00020\u0000*\u00020\u00002\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!H\u0007¢\u0006\u0004\b%\u0010&\u001a\u0013\u0010'\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b'\u0010(\"\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lo4/m;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Lv4/m4;", "transformOrigin", "Lv4/e4;", "shape", "", "clip", "Lv4/y3;", "renderEffect", "Lv4/r1;", "ambientShadowColor", "spotShadowColor", "Lv4/x2;", "compositingStrategy", "d", "(Lo4/m;FFFFFFFFFFJLv4/e4;ZLv4/y3;JJI)Lo4/m;", "Lv4/c1;", "blendMode", "Lv4/s1;", "colorFilter", "f", "(Lo4/m;FFFFFFFFFFJLv4/e4;ZLv4/y3;JJIILv4/s1;)Lo4/m;", "Lkotlin/Function1;", "Lv4/d3;", "Ll30/j0;", "block", "c", "(Lo4/m;Lz30/l;)Lo4/m;", "h", "(Lo4/m;)Lo4/m;", "Lv4/z3;", "a", "Lv4/z3;", "reusableGraphicsLayerScope", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static z3 f79868a;

    public static final o4.m c(o4.m mVar, z30.l<? super d3, l30.j0> lVar) {
        return mVar.x(new h1(lVar));
    }

    @l30.e
    public static final /* synthetic */ o4.m d(o4.m mVar, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, long j11, e4 e4Var, boolean z11, y3 y3Var, long j12, long j13, int i11) {
        return f(mVar, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, j11, e4Var, z11, y3Var, j12, j13, i11, c1.INSTANCE.B(), null);
    }

    public static final o4.m f(o4.m mVar, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, long j11, e4 e4Var, boolean z11, y3 y3Var, long j12, long j13, int i11, int i12, s1 s1Var) {
        return mVar.x(new GraphicsLayerElement(f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, j11, e4Var, z11, y3Var, j12, j13, i11, i12, s1Var, null));
    }

    public static /* synthetic */ o4.m g(o4.m mVar, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, long j11, e4 e4Var, boolean z11, y3 y3Var, long j12, long j13, int i11, int i12, s1 s1Var, int i13, Object obj) {
        return f(mVar, (i13 & 1) != 0 ? 1.0f : f11, (i13 & 2) != 0 ? 1.0f : f12, (i13 & 4) == 0 ? f13 : 1.0f, (i13 & 8) != 0 ? 0.0f : f14, (i13 & 16) != 0 ? 0.0f : f15, (i13 & 32) != 0 ? 0.0f : f16, (i13 & 64) != 0 ? 0.0f : f17, (i13 & 128) != 0 ? 0.0f : f18, (i13 & 256) == 0 ? f19 : 0.0f, (i13 & 512) != 0 ? 8.0f : f21, (i13 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? m4.INSTANCE.a() : j11, (i13 & 2048) != 0 ? x3.a() : e4Var, (i13 & 4096) != 0 ? false : z11, (i13 & 8192) != 0 ? null : y3Var, (i13 & 16384) != 0 ? e3.a() : j12, (32768 & i13) != 0 ? e3.a() : j13, (65536 & i13) != 0 ? x2.INSTANCE.a() : i11, (i13 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? c1.INSTANCE.B() : i12, (i13 & 262144) != 0 ? null : s1Var);
    }

    public static final o4.m h(o4.m mVar) {
        return androidx.compose.ui.platform.y1.b() ? mVar.x(g(o4.m.INSTANCE, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524287, null)) : mVar;
    }
}
