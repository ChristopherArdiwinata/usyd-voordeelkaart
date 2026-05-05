package a;

import android.os.Handler;
import android.os.HandlerThread;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.Observable;

/* JADX INFO: loaded from: classes.dex */
public class a0 extends Observable implements Window.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HandlerThread f6b = new HandlerThread(CircleProgressBar.h("Z\\Y[B\\OCo@N~aAP"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f7c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Window.Callback f8a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MotionEvent f9a;

        /* JADX INFO: Incorrect field signature: LECg; */
        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f10b;

        a(MotionEvent motionEvent, int i11) {
            this.f9a = motionEvent;
            this.f10b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.f452d = 1;
            z.f453e = 1;
            a0.this.setChanged();
            a0 a0Var = a0.this;
            MotionEvent motionEvent = this.f9a;
            int i11 = this.f10b;
            a0Var.notifyObservers(new l0(motionEvent, i11 != 1 ? 0 : 1, i11));
        }
    }

    a0(Window.Callback callback) {
        this.f8a = callback;
        if (f7c) {
            HandlerThread handlerThread = f6b;
            if (handlerThread.isAlive()) {
                return;
            }
            handlerThread.start();
        }
    }

    private void a(MotionEvent motionEvent, int i11) {
        try {
            if (f7c) {
                HandlerThread handlerThread = f6b;
                if (handlerThread.isAlive()) {
                    new Handler(handlerThread.getLooper()).post(new a(motionEvent, i11));
                    return;
                }
            }
            int i12 = 1;
            z.f452d = 1;
            z.f453e = 1;
            setChanged();
            if (i11 != 1) {
                i12 = 0;
            }
            notifyObservers(new l0(motionEvent, i12, i11));
        } catch (Exception e11) {
            e0.c(e11);
        }
    }

    public static void c() {
        f7c = true;
    }

    public static boolean d() {
        return f7c;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f8a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f8a.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.f8a.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f8a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            android.view.MotionEvent r1 = android.view.MotionEvent.obtain(r6)
            r2 = 2
            if (r0 == 0) goto L24
            r3 = 3
            r4 = 1
            if (r0 == r4) goto L20
            if (r0 == r2) goto L28
            r4 = 5
            if (r0 == r4) goto L24
            r2 = 6
            if (r0 == r2) goto L20
        L19:
            android.view.Window$Callback r0 = r5.f8a
            boolean r6 = r0.dispatchTouchEvent(r6)
            return r6
        L20:
            r5.a(r1, r3)
            goto L19
        L24:
            r5.a(r1, r2)
            goto L19
        L28:
            r5.a(r1, r4)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: a.a0.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f8a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        this.f8a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
        this.f8a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.f8a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.f8a.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i11, Menu menu) {
        return this.f8a.onCreatePanelMenu(i11, menu);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i11) {
        return this.f8a.onCreatePanelView(i11);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f8a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i11, MenuItem menuItem) {
        return this.f8a.onMenuItemSelected(i11, menuItem);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i11, Menu menu) {
        return this.f8a.onMenuOpened(i11, menu);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i11, Menu menu) {
        this.f8a.onPanelClosed(i11, menu);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i11, View view, Menu menu) {
        return this.f8a.onPreparePanel(i11, view, menu);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.f8a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f8a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z11) {
        this.f8a.onWindowFocusChanged(z11);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.f8a.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return this.f8a.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i11) {
        return this.f8a.onWindowStartingActionMode(callback, i11);
    }
}
