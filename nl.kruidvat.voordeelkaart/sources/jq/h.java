package jq;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    protected final i f42577a;

    protected h(@NonNull i iVar) {
        this.f42577a = iVar;
    }

    @NonNull
    public static i c(@NonNull Activity activity) {
        return d(new g(activity));
    }

    @NonNull
    protected static i d(@NonNull g gVar) {
        if (gVar.a()) {
            return o1.t(gVar.d());
        }
        if (gVar.b()) {
            return l1.a(gVar.c());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @NonNull
    public Activity b() {
        Activity activityL = this.f42577a.l();
        kq.q.l(activityL);
        return activityL;
    }

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(@NonNull Bundle bundle) {
    }

    public void e(int i11, int i12, Intent intent) {
    }

    public void a(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
    }
}
