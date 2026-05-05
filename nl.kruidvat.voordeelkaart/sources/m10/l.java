package m10;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: WaitingRoomStateBroadcaster.java */
/* JADX INFO: loaded from: classes5.dex */
public class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f49004a;

    public l(Context context) {
        this.f49004a = context;
    }

    @Override // m10.b
    public void a(String str) {
        Intent intent = new Intent("on-queue-passed");
        intent.putExtra("queue-it-token", str);
        c9.a.b(this.f49004a).d(intent);
    }

    @Override // m10.b
    public void b(String str) {
        Intent intent = new Intent("on-changed-queue-url");
        intent.putExtra("url", str);
        c9.a.b(this.f49004a).d(intent);
    }

    @Override // m10.b
    public void c() {
        c9.a.b(this.f49004a).d(new Intent("on-webview-close"));
    }

    @Override // m10.b
    public void d() {
        c9.a.b(this.f49004a).d(new Intent("queue-activity-closed"));
    }

    @Override // m10.b
    public void e() {
        c9.a.b(this.f49004a).d(new Intent("on-session-restart"));
    }

    @Override // m10.b
    public void f(String str) {
        Intent intent = new Intent("on-queue-error");
        intent.putExtra("error-message", str);
        c9.a.b(this.f49004a).d(intent);
    }
}
