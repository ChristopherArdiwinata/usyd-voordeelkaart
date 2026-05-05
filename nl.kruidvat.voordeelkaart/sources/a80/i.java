package a80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;

/* JADX INFO: compiled from: Zoomable.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0099\u0001\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2&\b\u0002\u0010\u000f\u001a \b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a4\u0010\u001a\u001a\u00020\n*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\t2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lo4/m;", "La80/f;", "zoomState", "", "zoomEnabled", "enableOneFingerZoom", "La80/d;", "scrollGesturePropagation", "Lkotlin/Function1;", "Lu4/e;", "Ll30/j0;", "onTap", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onDoubleTap", "onLongPress", "La80/c;", "mouseWheelZoom", "c", "(Lo4/m;La80/f;ZZLa80/d;Lz30/l;Lz30/p;Lz30/l;La80/c;)Lo4/m;", "", "targetScale", "position", "Li2/k;", "animationSpec", "a", "(La80/f;FJLi2/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "zoomable"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: Zoomable.kt */
    @kotlin.coroutines.jvm.internal.f(c = "net.engawapg.lib.zoomable.ZoomableKt$zoomable$1", f = "Zoomable.kt", l = {R.styleable.AppCompatTheme_dropdownListPreferredItemHeight}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu4/e;", "position", "Ll30/j0;", "<anonymous>", "(Lu4/e;)V"}, k = 3, mv = {2, 3, 0})
    public static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<u4.e, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ long f1174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f1175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f1176d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z11, f fVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1175c = z11;
            this.f1176d = fVar;
        }

        public final Object c(long j11, Continuation<? super j0> continuation) {
            return ((a) create(u4.e.d(j11), continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f1175c, this.f1176d, continuation);
            aVar.f1174b = ((u4.e) obj).getPackedValue();
            return aVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(u4.e eVar, Continuation<? super j0> continuation) {
            return c(eVar.getPackedValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            long j11 = this.f1174b;
            Object objF = q30.b.f();
            int i11 = this.f1173a;
            if (i11 == 0) {
                l30.v.b(obj);
                if (this.f1175c) {
                    f fVar = this.f1176d;
                    this.f1174b = j11;
                    this.f1173a = 1;
                    if (i.b(fVar, 2.5f, j11, null, this, 4, null) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public static final Object a(f fVar, float f11, long j11, i2.k<Float> kVar, Continuation<? super j0> continuation) {
        if (fVar.r() != 1.0f) {
            f11 = 1.0f;
        }
        Object objM = fVar.m(f11, j11, kVar, continuation);
        return objM == q30.b.f() ? objM : j0.f45804a;
    }

    public static /* synthetic */ Object b(f fVar, float f11, long j11, i2.k kVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            kVar = i2.l.j(0.0f, 0.0f, null, 7, null);
        }
        return a(fVar, f11, j11, kVar, continuation);
    }

    public static final o4.m c(o4.m mVar, f zoomState, boolean z11, boolean z12, d scrollGesturePropagation, z30.l<? super u4.e, j0> lVar, z30.p<? super u4.e, ? super Continuation<? super j0>, ? extends Object> pVar, z30.l<? super u4.e, j0> lVar2, c mouseWheelZoom) {
        kotlin.jvm.internal.s.i(mVar, "<this>");
        kotlin.jvm.internal.s.i(zoomState, "zoomState");
        kotlin.jvm.internal.s.i(scrollGesturePropagation, "scrollGesturePropagation");
        kotlin.jvm.internal.s.i(mouseWheelZoom, "mouseWheelZoom");
        return mVar.x(new ZoomableElement(zoomState, z11, z12, false, scrollGesturePropagation, lVar, pVar, lVar2, mouseWheelZoom, false));
    }

    public static /* synthetic */ o4.m d(o4.m mVar, f fVar, boolean z11, boolean z12, d dVar, z30.l lVar, z30.p pVar, z30.l lVar2, c cVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        if ((i11 & 8) != 0) {
            dVar = d.ContentEdge;
        }
        if ((i11 & 16) != 0) {
            lVar = null;
        }
        if ((i11 & 32) != 0) {
            pVar = new a(z11, fVar, null);
        }
        if ((i11 & 64) != 0) {
            lVar2 = null;
        }
        if ((i11 & 128) != 0) {
            cVar = c.EnabledWithCtrlKey;
        }
        return c(mVar, fVar, z11, z12, dVar, lVar, pVar, lVar2, cVar);
    }
}
