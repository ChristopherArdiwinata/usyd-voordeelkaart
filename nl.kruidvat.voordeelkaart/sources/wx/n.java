package wx;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import br.cm;
import br.em;
import br.fm;
import br.i1;
import br.lm;
import br.nk;
import br.sl;
import br.ul;
import br.xe;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class n implements l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final i1 f84950h = i1.i("com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f84951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f84952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f84953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f84954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final tx.b f84955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final nk f84956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private cm f84957g;

    n(Context context, tx.b bVar, nk nkVar) {
        this.f84954d = context;
        this.f84955e = bVar;
        this.f84956f = nkVar;
    }

    static boolean b(Context context) {
        return DynamiteModule.a(context, "com.google.mlkit.dynamite.barcode") > 0;
    }

    @Override // wx.l
    public final List a(xx.a aVar) throws MlKitException {
        if (this.f84957g == null) {
            e();
        }
        cm cmVar = (cm) q.l(this.f84957g);
        if (!this.f84951a) {
            try {
                cmVar.f();
                this.f84951a = true;
            } catch (RemoteException e11) {
                throw new MlKitException("Failed to init barcode scanner.", 13, e11);
            }
        }
        int iJ = aVar.j();
        if (aVar.e() == 35) {
            iJ = ((Image.Plane[]) q.l(aVar.h()))[0].getRowStride();
        }
        try {
            List listT3 = cmVar.t3(yx.d.b().a(aVar), new lm(aVar.e(), iJ, aVar.f(), yx.b.a(aVar.i()), SystemClock.elapsedRealtime()));
            ArrayList arrayList = new ArrayList();
            Iterator it = listT3.iterator();
            while (it.hasNext()) {
                arrayList.add(new ux.a(new m((sl) it.next()), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e12) {
            throw new MlKitException("Failed to run barcode scanner.", 13, e12);
        }
    }

    final cm c(DynamiteModule.a aVar, String str, String str2) throws RemoteException, DynamiteModule.LoadingException {
        boolean z11;
        fm fmVarW = em.w(DynamiteModule.e(this.f84954d, aVar, str).d(str2));
        tx.b bVar = this.f84955e;
        sq.b bVarT3 = sq.d.t3(this.f84954d);
        int iA = bVar.a();
        if (bVar.d()) {
            z11 = true;
        } else {
            this.f84955e.b();
            z11 = false;
        }
        return fmVarW.R1(bVarT3, new ul(iA, z11));
    }

    @Override // wx.l
    public final boolean e() throws MlKitException {
        if (this.f84957g != null) {
            return this.f84952b;
        }
        if (b(this.f84954d)) {
            this.f84952b = true;
            try {
                this.f84957g = c(DynamiteModule.f15174c, "com.google.mlkit.dynamite.barcode", "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e11) {
                throw new MlKitException("Failed to create thick barcode scanner.", 13, e11);
            } catch (DynamiteModule.LoadingException e12) {
                throw new MlKitException("Failed to load the bundled barcode module.", 13, e12);
            }
        } else {
            this.f84952b = false;
            if (!rx.m.a(this.f84954d, f84950h)) {
                if (!this.f84953c) {
                    rx.m.d(this.f84954d, i1.i("barcode", "tflite_dynamite"));
                    this.f84953c = true;
                }
                b.e(this.f84956f, xe.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.f84957g = c(DynamiteModule.f15173b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | DynamiteModule.LoadingException e13) {
                b.e(this.f84956f, xe.OPTIONAL_MODULE_INIT_ERROR);
                throw new MlKitException("Failed to create thin barcode scanner.", 13, e13);
            }
        }
        b.e(this.f84956f, xe.NO_ERROR);
        return this.f84952b;
    }

    @Override // wx.l
    public final void zzb() {
        cm cmVar = this.f84957g;
        if (cmVar != null) {
            try {
                cmVar.u3();
            } catch (RemoteException e11) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e11);
            }
            this.f84957g = null;
            this.f84951a = false;
        }
    }
}
