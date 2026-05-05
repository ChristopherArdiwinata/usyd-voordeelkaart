package kotlin;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.ui.platform.x2;
import com.adyen.threeds2.R;
import f5.b;
import f5.c;
import f5.d;
import f5.f;
import f5.i;
import kotlin.Metadata;
import o4.m;
import t4.g;
import t4.o;
import z30.l;

/* JADX INFO: compiled from: TextFieldFocusModifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo4/m;", "Lc3/n3;", "state", "Lt4/o;", "focusManager", "b", "(Lo4/m;Lc3/n3;Lt4/o;)Lo4/m;", "Lf5/b;", "", "keyCode", "", "c", "(Landroid/view/KeyEvent;I)Z", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p4 {

    /* JADX INFO: compiled from: TextFieldFocusModifier.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements l<b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f11923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3 f11924b;

        a(o oVar, n3 n3Var) {
            this.f11923a = oVar;
            this.f11924b = n3Var;
        }

        public final Boolean a(KeyEvent keyEvent) {
            InputDevice device = keyEvent.getDevice();
            boolean zJ = false;
            if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEvent.getSource() == 33554433) && c.e(d.b(keyEvent), c.INSTANCE.a()) && keyEvent.getSource() != 257)) {
                if (p4.c(keyEvent, 19)) {
                    zJ = this.f11923a.j(g.INSTANCE.h());
                } else if (p4.c(keyEvent, 20)) {
                    zJ = this.f11923a.j(g.INSTANCE.a());
                } else if (p4.c(keyEvent, 21)) {
                    zJ = this.f11923a.j(g.INSTANCE.d());
                } else if (p4.c(keyEvent, 22)) {
                    zJ = this.f11923a.j(g.INSTANCE.g());
                } else if (p4.c(keyEvent, 23)) {
                    x2 keyboardController = this.f11924b.getKeyboardController();
                    if (keyboardController != null) {
                        keyboardController.show();
                    }
                    zJ = true;
                }
            }
            return Boolean.valueOf(zJ);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Boolean invoke(b bVar) {
            return a(bVar.getNativeKeyEvent());
        }
    }

    public static final m b(m mVar, n3 n3Var, o oVar) {
        return f.b(mVar, new a(oVar, n3Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(KeyEvent keyEvent, int i11) {
        return i.b(d.a(keyEvent)) == i11;
    }
}
