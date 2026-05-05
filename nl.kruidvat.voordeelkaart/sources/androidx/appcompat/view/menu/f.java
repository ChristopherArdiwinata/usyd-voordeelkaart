package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.app.b;
import androidx.appcompat.view.menu.j;
import com.adjust.sdk.network.ErrorCodes;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* JADX INFO: compiled from: MenuDialogHelper.java */
/* JADX INFO: loaded from: classes.dex */
class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f3086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.appcompat.app.b f3087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    c f3088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j.a f3089d;

    public f(e eVar) {
        this.f3086a = eVar;
    }

    public void a() {
        androidx.appcompat.app.b bVar = this.f3087b;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void b(@NonNull e eVar, boolean z11) {
        if (z11 || eVar == this.f3086a) {
            a();
        }
        j.a aVar = this.f3089d;
        if (aVar != null) {
            aVar.b(eVar, z11);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public boolean c(@NonNull e eVar) {
        j.a aVar = this.f3089d;
        if (aVar != null) {
            return aVar.c(eVar);
        }
        return false;
    }

    public void d(IBinder iBinder) {
        e eVar = this.f3086a;
        b.a aVar = new b.a(eVar.u());
        c cVar = new c(aVar.b(), h0.g.f33215j);
        this.f3088c = cVar;
        cVar.d(this);
        this.f3086a.b(this.f3088c);
        aVar.c(this.f3088c.a(), this);
        View viewY = eVar.y();
        if (viewY != null) {
            aVar.e(viewY);
        } else {
            aVar.g(eVar.w()).q(eVar.x());
        }
        aVar.l(this);
        androidx.appcompat.app.b bVarA = aVar.a();
        this.f3087b = bVarA;
        bVarA.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f3087b.getWindow().getAttributes();
        attributes.type = ErrorCodes.MALFORMED_URL_EXCEPTION;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT;
        this.f3087b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i11) {
        this.f3086a.M((g) this.f3088c.a().getItem(i11), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f3088c.b(this.f3086a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i11 == 82 || i11 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f3087b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f3087b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f3086a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f3086a.performShortcut(i11, keyEvent, 0);
    }
}
