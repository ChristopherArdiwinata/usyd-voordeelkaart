package nx;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.maps.android.ui.RotationLayout;
import dx.d;
import dx.e;

/* JADX INFO: compiled from: IconGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f55385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewGroup f55386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RotationLayout f55387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f55388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f55389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f55391g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f55392h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f55393i;

    public b(Context context) {
        this.f55385a = context;
        this.f55393i = new a(context);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(d.f24598a, (ViewGroup) null);
        this.f55386b = viewGroup;
        RotationLayout rotationLayout = (RotationLayout) viewGroup.getChildAt(0);
        this.f55387c = rotationLayout;
        TextView textView = (TextView) rotationLayout.findViewById(dx.c.f24597a);
        this.f55388d = textView;
        this.f55389e = textView;
        h(1);
    }

    private static int a(int i11) {
        if (i11 == 3) {
            return -3407872;
        }
        if (i11 == 4) {
            return -16737844;
        }
        if (i11 == 5) {
            return -10053376;
        }
        if (i11 != 6) {
            return i11 != 7 ? -1 : -30720;
        }
        return -6736948;
    }

    private static int b(int i11) {
        return (i11 == 3 || i11 == 4 || i11 == 5 || i11 == 6 || i11 == 7) ? e.f24600b : e.f24599a;
    }

    public Bitmap c() {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f55386b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredWidth = this.f55386b.getMeasuredWidth();
        int measuredHeight = this.f55386b.getMeasuredHeight();
        this.f55386b.layout(0, 0, measuredWidth, measuredHeight);
        int i11 = this.f55390f;
        if (i11 == 1 || i11 == 3) {
            measuredHeight = this.f55386b.getMeasuredWidth();
            measuredWidth = this.f55386b.getMeasuredHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.eraseColor(0);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i12 = this.f55390f;
        if (i12 == 1) {
            canvas.translate(measuredWidth, 0.0f);
            canvas.rotate(90.0f);
        } else if (i12 == 2) {
            canvas.rotate(180.0f, measuredWidth / 2, measuredHeight / 2);
        } else if (i12 == 3) {
            canvas.translate(0.0f, measuredHeight);
            canvas.rotate(270.0f);
        }
        this.f55386b.draw(canvas);
        return bitmapCreateBitmap;
    }

    public Bitmap d(CharSequence charSequence) {
        TextView textView = this.f55388d;
        if (textView != null) {
            textView.setText(charSequence);
        }
        return c();
    }

    public void e(Drawable drawable) {
        this.f55386b.setBackgroundDrawable(drawable);
        if (drawable == null) {
            this.f55386b.setPadding(0, 0, 0, 0);
            return;
        }
        Rect rect = new Rect();
        drawable.getPadding(rect);
        this.f55386b.setPadding(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void f(int i11) {
        this.f55393i.a(i11);
        e(this.f55393i);
    }

    public void g(View view) {
        this.f55387c.removeAllViews();
        this.f55387c.addView(view);
        this.f55389e = view;
        View viewFindViewById = this.f55387c.findViewById(dx.c.f24597a);
        this.f55388d = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
    }

    public void h(int i11) {
        f(a(i11));
        j(this.f55385a, b(i11));
    }

    public void i(int i11) {
        j(this.f55385a, i11);
    }

    public void j(Context context, int i11) {
        TextView textView = this.f55388d;
        if (textView != null) {
            textView.setTextAppearance(context, i11);
        }
    }
}
