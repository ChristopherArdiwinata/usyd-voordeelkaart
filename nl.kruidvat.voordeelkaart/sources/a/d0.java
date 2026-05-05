package a;

import Flb.Mmh;
import KtM.GED.LNc.Tqe;
import android.content.Context;
import android.content.SharedPreferences;
import com.adyen.threeds2.R;
import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f120d = 6216;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f121e = 1999;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final d0 f122f = new d0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f123a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Mmh f124b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AtomicReference f125c = new AtomicReference();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Tqe f126a;

        a(d0 d0Var) {
            this.f126a = d0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f126a.a();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d0.this.o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        int i11;
        int i12;
        int i13;
        int i14;
        String strH = CircleProgressBar.h("J`q|B[hJV@c~eLG");
        String strH2 = CircleProgressBar.h("Pkv{DH@BXHNx&GC@B\\");
        if ((f121e ^ 1999) == 0) {
            x.f(strH, strH2, new Throwable[0]);
            b();
            return;
        }
        do {
            i11 = f121e;
            i12 = i11 + 13;
            if (i12 == 68) {
                f121e = ((i11 * 32) ^ 4325) >> 16;
                if ((f120d ^ 6216) != 0) {
                    while (true) {
                        i13 = f120d;
                        int i15 = i13 + 65;
                        if (i15 != 83) {
                            if (i15 == 95) {
                                break;
                            } else if (i15 == 175) {
                                f120d = ((i13 % 24) >> 22) % 20;
                            }
                        }
                        f120d = ((f120d ^ 2557) + i13) * 31;
                    }
                    f120d = ((i13 ^ 1549) * 45) + i13;
                }
            } else if (i12 == 70) {
                f121e = ((f121e * 5) + i11) % 86;
                break;
            } else if (i12 != 74) {
            }
            f121e = (f121e + i11) * 98;
            f121e = ((f121e * 5) + i11) % 86;
            break;
        } while (i12 != 201);
        do {
            f121e = ((f121e ^ 3441) % 55) + i11;
        } while ((f120d ^ 6216) == 0);
        do {
            i14 = f120d;
        } while (i14 + 78 != 56);
        while (true) {
            f120d = (f120d >> 100) + i14;
        }
    }

    private synchronized void b() {
        int i11;
        try {
            Context context = this.f123a;
            if (context != null) {
                SharedPreferences sharedPreferences = context.getSharedPreferences(CircleProgressBar.h("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0);
                this.f124b.set(sharedPreferences.getString(CircleProgressBar.h("j`q|B[sOCUA"), null));
                this.f125c.set(sharedPreferences.getString(CircleProgressBar.h("jv@|DNBJN"), null));
                return;
            }
            String strH = CircleProgressBar.h("J`q|B[hJV@c~eLG");
            if (f121e > 1998) {
                x.h(strH, CircleProgressBar.h("uj~kiHXJ\u0018\u0001cphPG[^\u0019QD\u000eSIW^"), new Throwable[0]);
                return;
            }
            while (true) {
                int i12 = f121e;
                int i13 = i12 + 26;
                if (i13 == 22) {
                    while (true) {
                        f121e = (f121e * 4650) >> 111;
                    }
                } else if (i13 != 156) {
                    if (i13 == 238) {
                        f121e = (i12 + i12) % 63;
                        break;
                    }
                } else {
                    break;
                }
            }
            do {
                f121e = (f121e % 106) >> 16;
            } while ((f120d ^ 6216) == 0);
            while (true) {
                i11 = f120d;
                int i14 = i11 + 65;
                if (i14 != 27) {
                    if (i14 == 114) {
                        f120d = (f120d + i11) % 111;
                        break;
                    }
                } else {
                    break;
                }
            }
            while (true) {
                f120d = ((f120d % R.styleable.AppCompatTheme_windowFixedWidthMinor) + i11) ^ 3415;
                f120d = (f120d + i11) % 111;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static d0 f() {
        return f122f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void o() {
        Context context = this.f123a;
        if (context == null) {
            x.h(CircleProgressBar.h("J`q|B[hJV@c~eLG"), CircleProgressBar.h("jdijiHXJ\u0018\u0001cphPG[^\u0019QD\u000eSIW^"), new Throwable[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(CircleProgressBar.h("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).edit();
        editorEdit.putString(CircleProgressBar.h("j`q|B[sOCUA"), (String) this.f124b.get());
        editorEdit.putString(CircleProgressBar.h("jv@|DNBJN"), (String) this.f125c.get());
        editorEdit.commit();
    }

    public String e() {
        return (String) this.f124b.get();
    }

    public synchronized String g() {
        Context context = this.f123a;
        if (context == null) {
            x.h(CircleProgressBar.h("J`q|B[hJV@c~eLG"), CircleProgressBar.h("~`kCLZXxqiAln\u001e\u0002`EWLRVI\u001cRA\u0011^ZZY"), new Throwable[0]);
            return "";
        }
        String string = context.getSharedPreferences(CircleProgressBar.h("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).getString(CircleProgressBar.h("jv@gLZD"), null);
        if (string == null) {
            string = "";
        }
        return string;
    }

    public String h() {
        Context context = this.f123a;
        if (context == null) {
            x.h(CircleProgressBar.h("J`q|B[hJV@c~eLG"), CircleProgressBar.h("~`k_B~~NQQOquA\u0018\u0003iVVCKEH\u001b[B\u0010ACYX"), new Throwable[0]);
            return "";
        }
        String string = context.getSharedPreferences(CircleProgressBar.h("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).getString(CircleProgressBar.h("ijhP_L_[MOSz"), null);
        return string != null ? string : "";
    }

    public String i() {
        return this.f125c.get() != null ? (String) this.f125c.get() : "";
    }

    public final void j(Context context) {
        this.f123a = context;
        new Thread(new a(this)).start();
    }

    public boolean k() {
        return this.f124b.get() != null;
    }

    public void l(String str, String str2) {
        this.f124b.set(str);
        this.f125c.set(str2);
        new Thread(new b()).start();
    }

    public synchronized void m(String str) {
        Context context = this.f123a;
        if (context == null) {
            x.h(CircleProgressBar.h("J`q|B[hJV@c~eLG"), CircleProgressBar.h("jdij}F{yGRPphWG\u0019\nzWYZXDO\u0012XC\u000fX@X_"), new Throwable[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(CircleProgressBar.h("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).edit();
        editorEdit.putString(CircleProgressBar.h("ijhP_L_[MOSz"), str);
        editorEdit.commit();
    }

    public synchronized void n(String str) {
        Context context = this.f123a;
        if (context == null) {
            x.h(CircleProgressBar.h("J`q|B[hJV@c~eLG"), CircleProgressBar.h("jdij~zdJQI\u001a?EKLWOAL\u0017GN\u001cUG]\\"), new Throwable[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(CircleProgressBar.h("zjr!LBMFCH\u000e}iPOBD\u0017HEK[YIW_SJE"), 0).edit();
        editorEdit.putString(CircleProgressBar.h("jv@gLZD"), str);
        editorEdit.commit();
    }
}
