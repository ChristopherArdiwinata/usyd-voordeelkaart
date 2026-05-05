package kp;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC3836g4;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import l30.m;
import l30.n;
import l6.u;
import u4.k;
import v4.f0;
import v4.g0;
import v4.l1;
import v4.s1;
import x4.f;

/* JADX INFO: compiled from: DrawablePainter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0007*\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR+\u0010'\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R+\u0010.\u001a\u00020(2\u0006\u0010 \u001a\u00020(8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u00105\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010+¨\u00066"}, d2 = {"Lkp/b;", "Lz4/c;", "Lz3/g4;", "Landroid/graphics/drawable/Drawable;", "drawable", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "Ll30/j0;", "c", "()V", "d", "h", "", "alpha", "", "a", "(F)Z", "Lv4/s1;", "colorFilter", "b", "(Lv4/s1;)Z", "Ll6/u;", "layoutDirection", "e", "(Ll6/u;)Z", "Lx4/f;", "m", "(Lx4/f;)V", "Landroid/graphics/drawable/Drawable;", "u", "()Landroid/graphics/drawable/Drawable;", "", "<set-?>", "i", "Lz3/i2;", "t", "()I", "w", "(I)V", "drawInvalidateTick", "Lu4/k;", "j", "v", "()J", "x", "(J)V", "drawableIntrinsicSize", "Landroid/graphics/drawable/Drawable$Callback;", "k", "Ll30/m;", "s", "()Landroid/graphics/drawable/Drawable$Callback;", "callback", "intrinsicSize", "drawablepainter_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends z4.c implements InterfaceC3836g4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final Drawable drawable;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 drawInvalidateTick;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 drawableIntrinsicSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final m callback;

    /* JADX INFO: compiled from: DrawablePainter.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45284a;

        static {
            int[] iArr = new int[u.values().length];
            try {
                iArr[u.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45284a = iArr;
        }
    }

    /* JADX INFO: renamed from: kp.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawablePainter.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"kp/b$b", "Landroid/graphics/drawable/Drawable$Callback;", "Landroid/graphics/drawable/Drawable;", "d", "Ll30/j0;", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Ljava/lang/Runnable;", "what", "", "time", "scheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V", "unscheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V", "drawablepainter_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0650b implements Drawable.Callback {
        C0650b() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable d11) {
            s.i(d11, "d");
            b.this.w(b.this.t() + 1);
            b bVar = b.this;
            bVar.x(d.e(bVar.getDrawable()));
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable d11, Runnable what, long time) {
            s.i(d11, "d");
            s.i(what, "what");
            d.f().postAtTime(what, time);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable d11, Runnable what) {
            s.i(d11, "d");
            s.i(what, "what");
            d.f().removeCallbacks(what);
        }
    }

    public b(Drawable drawable) {
        s.i(drawable, "drawable");
        this.drawable = drawable;
        this.drawInvalidateTick = C3886n5.e(0, null, 2, null);
        this.drawableIntrinsicSize = C3886n5.e(k.c(d.e(drawable)), null, 2, null);
        this.callback = n.b(new z30.a() { // from class: kp.a
            @Override // z30.a
            public final Object invoke() {
                return b.r(this.f45279a);
            }
        });
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0650b r(b bVar) {
        return bVar.new C0650b();
    }

    private final Drawable.Callback s() {
        return (Drawable.Callback) this.callback.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final int t() {
        return ((Number) this.drawInvalidateTick.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long v() {
        return ((k) this.drawableIntrinsicSize.getValue()).getPackedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int i11) {
        this.drawInvalidateTick.setValue(Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(long j11) {
        this.drawableIntrinsicSize.setValue(k.c(j11));
    }

    @Override // z4.c
    protected boolean a(float alpha) {
        this.drawable.setAlpha(f40.k.n(b40.a.e(alpha * 255), 0, 255));
        return true;
    }

    @Override // z4.c
    protected boolean b(s1 colorFilter) {
        this.drawable.setColorFilter(colorFilter != null ? g0.b(colorFilter) : null);
        return true;
    }

    @Override // kotlin.InterfaceC3836g4
    public void c() {
        this.drawable.setCallback(s());
        this.drawable.setVisible(true, true);
        Object obj = this.drawable;
        if (obj instanceof Animatable) {
            ((Animatable) obj).start();
        }
    }

    @Override // kotlin.InterfaceC3836g4
    public void d() {
        h();
    }

    @Override // z4.c
    protected boolean e(u layoutDirection) {
        s.i(layoutDirection, "layoutDirection");
        Drawable drawable = this.drawable;
        int i11 = a.f45284a[layoutDirection.ordinal()];
        int i12 = 1;
        if (i11 == 1) {
            i12 = 0;
        } else if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return drawable.setLayoutDirection(i12);
    }

    @Override // kotlin.InterfaceC3836g4
    public void h() {
        Object obj = this.drawable;
        if (obj instanceof Animatable) {
            ((Animatable) obj).stop();
        }
        this.drawable.setVisible(false, false);
        this.drawable.setCallback(null);
    }

    @Override // z4.c
    /* JADX INFO: renamed from: k */
    public long getIntrinsicSize() {
        return v();
    }

    @Override // z4.c
    protected void m(f fVar) {
        s.i(fVar, "<this>");
        l1 l1VarE = fVar.getDrawContext().e();
        t();
        try {
            l1VarE.q();
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 28 || i11 >= 31 || !tn.a.a(this.drawable)) {
                this.drawable.setBounds(0, 0, b40.a.e(k.i(fVar.a())), b40.a.e(k.g(fVar.a())));
            } else {
                l1VarE.f(k.i(fVar.a()) / k.i(getIntrinsicSize()), k.g(fVar.a()) / k.g(getIntrinsicSize()));
            }
            this.drawable.draw(f0.d(l1VarE));
            l1VarE.n();
        } catch (Throwable th2) {
            l1VarE.n();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Drawable getDrawable() {
        return this.drawable;
    }
}
