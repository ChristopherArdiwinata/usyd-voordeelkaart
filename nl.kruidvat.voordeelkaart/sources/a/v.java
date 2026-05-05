package a;

/* JADX INFO: loaded from: classes.dex */
class v implements Runnable {
    v() {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!w.b().booleanValue() || w.f421c.getLinkAddresses().isEmpty()) {
            w.f422d.postDelayed(this, 100L);
            return;
        }
        if (!com.cyberfend.cyfsecurity.c.c()) {
            com.cyberfend.cyfsecurity.c.b(false, w.f420b);
        }
        w.f422d.removeCallbacks(this);
        w.e();
    }
}
