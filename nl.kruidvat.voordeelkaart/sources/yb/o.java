package yb;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.z1;
import coil3.request.NullRequestDataException;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f70.k0;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3804c0;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3901q;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import l30.j0;
import lc.ImageRequest;
import mc.Size;
import mc.a;
import v4.f3;
import xb.e;
import xb.r;
import yb.o;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a_\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00102\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00102\u0014\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00102\u0014\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u0005H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010\"\u001a\u00020!*\u00020 H\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010&\u001a\u00020%*\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001b\u0010*\u001a\u00020(*\u00020 2\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010-\u001a\u00020(*\u00020 2\u0006\u0010,\u001a\u00020(H\u0000¢\u0006\u0004\b-\u0010+\u001a\u0013\u00100\u001a\u00020/*\u00020.H\u0000¢\u0006\u0004\b0\u00101\u001a\u0011\u00103\u001a\u0004\u0018\u000102H\u0001¢\u0006\u0004\b3\u00104\u001a\u0017\u00106\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u0002H\u0000¢\u0006\u0004\b6\u00107\u001a!\u0010<\u001a\u00020;2\u0006\u00109\u001a\u0002082\b\b\u0002\u0010:\u001a\u000208H\u0002¢\u0006\u0004\b<\u0010=\"\u001a\u0010C\u001a\u00020>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u001a\u0010H\u001a\u00020 8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\" \u0010O\u001a\u0004\u0018\u00010J*\u00020I8@X\u0080\u0004¢\u0006\f\u0012\u0004\bM\u0010N\u001a\u0004\bK\u0010L¨\u0006P"}, d2 = {"", "model", "Llc/f;", "l", "(Ljava/lang/Object;Lz3/q;I)Llc/f;", "Ll5/l;", "contentScale", "m", "(Ljava/lang/Object;Ll5/l;Lz3/q;I)Llc/f;", "Lmc/i;", "k", "(Ll5/l;Lz3/q;I)Lmc/i;", "Lz4/c;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lxb/e$c;", "r", "(Lz4/c;Lz4/c;Lz4/c;)Lz30/l;", "Lxb/e$c$c;", "Ll30/j0;", "onLoading", "Lxb/e$c$d;", "onSuccess", "Lxb/e$c$b;", "onError", "h", "(Lz30/l;Lz30/l;Lz30/l;)Lz30/l;", "Lmc/f;", "p", "(Ll5/l;)Lmc/f;", "Ll6/c;", "Lmc/g;", "q", "(J)Lmc/g;", "", "Lmc/a;", "n", "(I)Lmc/a;", "", OTUXParamsKeys.OT_UX_WIDTH, "d", "(JF)F", OTUXParamsKeys.OT_UX_HEIGHT, "c", "Lu4/k;", "Ll6/s;", "o", "(J)J", "Lxb/h;", "j", "(Lz3/q;I)Lxb/h;", "request", "v", "(Llc/f;)V", "", "name", OTUXParamsKeys.OT_UX_DESCRIPTION, "", "t", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;", "Ll5/v0;", "a", "Ll5/v0;", "f", "()Ll5/v0;", "UseMinConstraintsMeasurePolicy", "b", "J", "g", "()J", "ZeroConstraints", "Lp30/h;", "Lf70/k0;", "e", "(Lp30/h;)Lf70/k0;", "getDispatcher$annotations", "(Lp30/h;)V", "dispatcher", "coil-compose-core_release"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final InterfaceC2455v0 f90257a = a.f90259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f90258b = l6.d.b(0, 0, 0, 0, 5, null);

    /* JADX INFO: compiled from: utils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f90259a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(AbstractC2444s1.a aVar) {
            return j0.f45804a;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.c.n(j11), l6.c.m(j11), null, new z30.l() { // from class: yb.n
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return o.a.c((AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
    }

    public static final float c(long j11, float f11) {
        return f40.k.m(f11, l6.c.m(j11), l6.c.k(j11));
    }

    public static final float d(long j11, float f11) {
        return f40.k.m(f11, l6.c.n(j11), l6.c.l(j11));
    }

    public static final k0 e(p30.h hVar) {
        return (k0) hVar.get(k0.INSTANCE);
    }

    public static final InterfaceC2455v0 f() {
        return f90257a;
    }

    public static final long g() {
        return f90258b;
    }

    public static final z30.l<e.c, j0> h(final z30.l<? super e.c.Loading, j0> lVar, final z30.l<? super e.c.Success, j0> lVar2, final z30.l<? super e.c.Error, j0> lVar3) {
        if (lVar == null && lVar2 == null && lVar3 == null) {
            return null;
        }
        return new z30.l() { // from class: yb.m
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o.i(lVar, lVar2, lVar3, (e.c) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(z30.l lVar, z30.l lVar2, z30.l lVar3, e.c cVar) {
        if (cVar instanceof e.c.Loading) {
            if (lVar != null) {
                lVar.invoke(cVar);
            }
        } else if (cVar instanceof e.c.Success) {
            if (lVar2 != null) {
                lVar2.invoke(cVar);
            }
        } else if (cVar instanceof e.c.Error) {
            if (lVar3 != null) {
                lVar3.invoke(cVar);
            }
        } else if (!(cVar instanceof e.c.a)) {
            throw new NoWhenBranchMatchedException();
        }
        return j0.f45804a;
    }

    public static final xb.h j(InterfaceC3901q interfaceC3901q, int i11) {
        xb.h hVar;
        if (C3804c0.m()) {
            C3804c0.q(-2074249623, i11, -1, "coil3.compose.internal.previewHandler (utils.kt:218)");
        }
        if (((Boolean) interfaceC3901q.Q(z1.a())).booleanValue()) {
            interfaceC3901q.Y(2019071620);
            hVar = (xb.h) interfaceC3901q.Q(r.c());
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(2019129125);
            interfaceC3901q.R();
            hVar = null;
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return hVar;
    }

    private static final mc.i k(InterfaceC2414l interfaceC2414l, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-894086142, i11, -1, "coil3.compose.internal.rememberSizeResolver (utils.kt:86)");
        }
        boolean zE = s.e(interfaceC2414l, InterfaceC2414l.INSTANCE.g());
        boolean zB = interfaceC3901q.b(zE);
        Object objE = interfaceC3901q.E();
        if (zB || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = zE ? mc.i.f49707b : new xb.j();
            interfaceC3901q.w(objE);
        }
        mc.i iVar = (mc.i) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return iVar;
    }

    public static final ImageRequest l(Object obj, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(1319639034);
        if (C3804c0.m()) {
            C3804c0.q(1319639034, i11, -1, "coil3.compose.internal.requestOf (utils.kt:42)");
        }
        if (obj instanceof ImageRequest) {
            interfaceC3901q.Y(1530922508);
            ImageRequest imageRequest = (ImageRequest) obj;
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return imageRequest;
        }
        interfaceC3901q.Y(1530961754);
        Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
        boolean zX = interfaceC3901q.X(context) | interfaceC3901q.X(obj);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new ImageRequest.a(context).c(obj).a();
            interfaceC3901q.w(objE);
        }
        ImageRequest imageRequest2 = (ImageRequest) objE;
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return imageRequest2;
    }

    public static final ImageRequest m(Object obj, InterfaceC2414l interfaceC2414l, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-329318062);
        if (C3804c0.m()) {
            C3804c0.q(-329318062, i11, -1, "coil3.compose.internal.requestOfWithSizeResolver (utils.kt:61)");
        }
        if (!(obj instanceof ImageRequest)) {
            interfaceC3901q.Y(-1008549326);
            Context context = (Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d());
            mc.i iVarK = k(interfaceC2414l, interfaceC3901q, (i11 >> 3) & 14);
            boolean zX = interfaceC3901q.X(context) | interfaceC3901q.X(obj) | interfaceC3901q.X(iVarK);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new ImageRequest.a(context).c(obj).g(iVarK).a();
                interfaceC3901q.w(objE);
            }
            ImageRequest imageRequest = (ImageRequest) objE;
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return imageRequest;
        }
        interfaceC3901q.Y(-1008895720);
        ImageRequest imageRequest2 = (ImageRequest) obj;
        if (imageRequest2.getDefined().getSizeResolver() != null) {
            interfaceC3901q.Y(-1008855668);
            interfaceC3901q.R();
            interfaceC3901q.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            interfaceC3901q.R();
            return imageRequest2;
        }
        interfaceC3901q.Y(-1008807494);
        mc.i iVarK2 = k(interfaceC2414l, interfaceC3901q, (i11 >> 3) & 14);
        boolean zX2 = interfaceC3901q.X(imageRequest2) | interfaceC3901q.X(iVarK2);
        Object objE2 = interfaceC3901q.E();
        if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
            objE2 = ImageRequest.A(imageRequest2, null, 1, null).g(iVarK2).a();
            interfaceC3901q.w(objE2);
        }
        ImageRequest imageRequest3 = (ImageRequest) objE2;
        interfaceC3901q.R();
        interfaceC3901q.R();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return imageRequest3;
    }

    private static final mc.a n(int i11) {
        return i11 != Integer.MAX_VALUE ? a.C0743a.a(mc.b.a(i11)) : a.b.f49698a;
    }

    public static final long o(long j11) {
        int iE = b40.a.e(Float.intBitsToFloat((int) (j11 >> 32)));
        return l6.s.c((((long) b40.a.e(Float.intBitsToFloat((int) (j11 & 4294967295L)))) & 4294967295L) | (((long) iE) << 32));
    }

    public static final mc.f p(InterfaceC2414l interfaceC2414l) {
        InterfaceC2414l.Companion companion = InterfaceC2414l.INSTANCE;
        return (s.e(interfaceC2414l, companion.e()) || s.e(interfaceC2414l, companion.f())) ? mc.f.FIT : mc.f.FILL;
    }

    public static final Size q(long j11) {
        return new Size(n(l6.c.l(j11)), n(l6.c.k(j11)));
    }

    public static final z30.l<e.c, e.c> r(final z4.c cVar, final z4.c cVar2, final z4.c cVar3) {
        return (cVar == null && cVar2 == null && cVar3 == null) ? xb.e.INSTANCE.a() : new z30.l() { // from class: yb.l
            @Override // z30.l
            public final Object invoke(Object obj) {
                return o.s(cVar, cVar3, cVar2, (e.c) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e.c s(z4.c cVar, z4.c cVar2, z4.c cVar3, e.c cVar4) {
        if (cVar4 instanceof e.c.Loading) {
            e.c.Loading loading = (e.c.Loading) cVar4;
            return cVar != null ? loading.a(cVar) : loading;
        }
        boolean z11 = cVar4 instanceof e.c.Error;
        e.c cVar5 = cVar4;
        if (z11) {
            e.c.Error error = (e.c.Error) cVar4;
            boolean z12 = error.getResult().getThrowable() instanceof NullRequestDataException;
            cVar5 = error;
            cVar5 = error;
            if (z12) {
                if (cVar2 != null) {
                    return e.c.Error.b(error, cVar2, null, 2, null);
                }
            } else if (cVar3 != null) {
                return e.c.Error.b(error, cVar3, null, 2, null);
            }
        }
        return cVar5;
    }

    private static final Void t(String str, String str2) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + str2);
    }

    static /* synthetic */ Void u(String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "If you wish to display this " + str + ", use androidx.compose.foundation.Image.";
        }
        return t(str, str2);
    }

    public static final void v(ImageRequest imageRequest) {
        Object data = imageRequest.getData();
        if (data instanceof ImageRequest.a) {
            t("ImageRequest.Builder", "Did you forget to call ImageRequest.Builder.build()?");
            throw new KotlinNothingValueException();
        }
        if (data instanceof f3) {
            u("ImageBitmap", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (data instanceof a5.d) {
            u("ImageVector", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (data instanceof z4.c) {
            u("Painter", null, 2, null);
            throw new KotlinNothingValueException();
        }
        p.a(imageRequest);
    }
}
