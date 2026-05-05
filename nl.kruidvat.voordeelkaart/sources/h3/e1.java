package h3;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.textclassifier.TextClassification;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import f3.TextContextMenuRemoteActionItem;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import t2.x3;
import v4.l1;
import v4.r1;

/* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u00020\u0006*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lh3/e1;", "", "<init>", "()V", "Landroid/graphics/drawable/Icon;", "icon", "Ll30/j0;", "j", "(Landroid/graphics/drawable/Icon;Lz3/q;I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "i", "(Landroid/graphics/drawable/Drawable;Lz3/q;I)V", "Lo2/r;", "Landroid/content/Context;", "context", "Lf3/h;", "component", "q", "(Lo2/r;Landroid/content/Context;Lf3/h;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e1 f34144a = new e1();

    /* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements z30.q<r1, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Drawable f34145a;

        a(Drawable drawable) {
            this.f34145a = drawable;
        }

        public final void a(long j11, InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1123224187, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:247)");
            }
            e1.f34144a.i(this.f34145a, interfaceC3901q, 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(r1 r1Var, InterfaceC3901q interfaceC3901q, Integer num) {
            a(r1Var.getValue(), interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements z30.q<r1, InterfaceC3901q, Integer, l30.j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RemoteAction f34146a;

        b(RemoteAction remoteAction) {
            this.f34146a = remoteAction;
        }

        public final void a(long j11, InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1261173016, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:257)");
            }
            e1.f34144a.j(this.f34146a.getIcon(), interfaceC3901q, 48);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.q
        public /* bridge */ /* synthetic */ l30.j0 invoke(r1 r1Var, InterfaceC3901q interfaceC3901q, Integer num) {
            a(r1Var.getValue(), interfaceC3901q, num.intValue());
            return l30.j0.f45804a;
        }
    }

    private e1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(final Drawable drawable, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(257732500);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(drawable) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(257732500, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:274)");
            }
            o4.m mVarR = x3.r(o4.m.INSTANCE, o2.s.f55492a.g());
            boolean zG = interfaceC3901qJ.G(drawable);
            Object objE = interfaceC3901qJ.E();
            if (zG || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.l() { // from class: h3.c1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return e1.m(drawable, (x4.f) obj);
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            t2.s.b(s4.k.b(mVarR, (z30.l) objE), interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: h3.d1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e1.n(this.f34136a, drawable, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(final Icon icon, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3878m4 interfaceC3878m4M;
        z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2116504409);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(icon) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(this) ? 32 : 16;
        }
        if (interfaceC3901qJ.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2116504409, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:267)");
            }
            Context context = (Context) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.d());
            boolean zX = interfaceC3901qJ.X(icon) | interfaceC3901qJ.X(context);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = icon.loadDrawable(context);
                interfaceC3901qJ.w(objE);
            }
            Drawable drawable = (Drawable) objE;
            if (drawable == null) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    pVar = new z30.p() { // from class: h3.a1
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return e1.k(this.f34118a, icon, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3878m4M.a(pVar);
                }
                return;
            }
            i(drawable, interfaceC3901qJ, i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            pVar = new z30.p() { // from class: h3.b1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e1.l(this.f34123a, icon, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 k(e1 e1Var, Icon icon, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        e1Var.j(icon, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 l(e1 e1Var, Icon icon, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        e1Var.j(icon, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(Drawable drawable, x4.f fVar) {
        l1 l1VarE = fVar.getDrawContext().e();
        drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (fVar.a() >> 32)), (int) Float.intBitsToFloat((int) (fVar.a() & 4294967295L)));
        drawable.draw(v4.f0.d(l1VarE));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 n(e1 e1Var, Drawable drawable, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        e1Var.i(drawable, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(TextClassification textClassification, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(950061013);
        if (C3804c0.m()) {
            C3804c0.q(950061013, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:246)");
        }
        String strValueOf = String.valueOf(textClassification.getLabel());
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return strValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(Context context, TextClassification textClassification) throws PendingIntent.CanceledException {
        u0.f34232a.a(context, textClassification);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t(RemoteAction remoteAction, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-1376593684);
        if (C3804c0.m()) {
            C3804c0.q(-1376593684, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.TextContextMenuHelperApi28.textClassificationItem.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:254)");
        }
        String string = remoteAction.getTitle().toString();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 u(RemoteAction remoteAction) throws PendingIntent.CanceledException {
        u0.f34232a.b(remoteAction.getActionIntent());
        return l30.j0.f45804a;
    }

    public final void q(o2.r rVar, final Context context, TextContextMenuRemoteActionItem textContextMenuRemoteActionItem) {
        if (context == null) {
            return;
        }
        int index = textContextMenuRemoteActionItem.getIndex();
        final TextClassification textClassification = textContextMenuRemoteActionItem.getTextClassification();
        if (index < 0) {
            z30.p pVar = new z30.p() { // from class: h3.w0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e1.r(textClassification, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            Drawable icon = textClassification.getIcon();
            o2.r.g(rVar, pVar, null, false, icon != null ? h4.m.c(-1123224187, true, new a(icon)) : null, new z30.a() { // from class: h3.x0
                @Override // z30.a
                public final Object invoke() {
                    return e1.s(context, textClassification);
                }
            }, 6, null);
        } else {
            final RemoteAction remoteActionA = v0.a(textClassification.getActions().get(index));
            o2.r.g(rVar, new z30.p() { // from class: h3.y0
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return e1.t(remoteActionA, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            }, null, false, ((index == 0) || remoteActionA.shouldShowIcon()) ? h4.m.c(-1261173016, true, new b(remoteActionA)) : null, new z30.a() { // from class: h3.z0
                @Override // z30.a
                public final Object invoke() {
                    return e1.u(remoteActionA);
                }
            }, 6, null);
        }
    }
}
