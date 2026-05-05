package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import o9.c;
import o9.g;

/* JADX INFO: loaded from: classes3.dex */
public class SeekBarPreference extends Preference {
    int N;
    int Q;
    boolean W1;
    private int X;
    private final SeekBar.OnSeekBarChangeListener X1;
    private int Y;
    private final View.OnKeyListener Y1;
    boolean Z;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    SeekBar f7882d1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private TextView f7883s1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    boolean f7884x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f7885y1;

    class a implements SeekBar.OnSeekBarChangeListener {
        a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (z11) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (seekBarPreference.W1 || !seekBarPreference.Z) {
                    seekBarPreference.N(seekBar);
                    return;
                }
            }
            SeekBarPreference seekBarPreference2 = SeekBarPreference.this;
            seekBarPreference2.O(i11 + seekBarPreference2.Q);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.Z = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.Z = false;
            int progress = seekBar.getProgress();
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (progress + seekBarPreference.Q != seekBarPreference.N) {
                seekBarPreference.N(seekBar);
            }
        }
    }

    class b implements View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i11, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.f7884x1 && (i11 == 21 || i11 == 22)) || i11 == 23 || i11 == 66) {
                return false;
            }
            SeekBar seekBar = seekBarPreference.f7882d1;
            if (seekBar != null) {
                return seekBar.onKeyDown(i11, keyEvent);
            }
            Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            return false;
        }
    }

    public SeekBarPreference(@NonNull Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.X1 = new a();
        this.Y1 = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.C0, i11, i12);
        this.Q = typedArrayObtainStyledAttributes.getInt(g.F0, 0);
        K(typedArrayObtainStyledAttributes.getInt(g.D0, 100));
        L(typedArrayObtainStyledAttributes.getInt(g.G0, 0));
        this.f7884x1 = typedArrayObtainStyledAttributes.getBoolean(g.E0, true);
        this.f7885y1 = typedArrayObtainStyledAttributes.getBoolean(g.H0, false);
        this.W1 = typedArrayObtainStyledAttributes.getBoolean(g.I0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void M(int i11, boolean z11) {
        int i12 = this.Q;
        if (i11 < i12) {
            i11 = i12;
        }
        int i13 = this.X;
        if (i11 > i13) {
            i11 = i13;
        }
        if (i11 != this.N) {
            this.N = i11;
            O(i11);
            E(i11);
            if (z11) {
                u();
            }
        }
    }

    public final void K(int i11) {
        int i12 = this.Q;
        if (i11 < i12) {
            i11 = i12;
        }
        if (i11 != this.X) {
            this.X = i11;
            u();
        }
    }

    public final void L(int i11) {
        if (i11 != this.Y) {
            this.Y = Math.min(this.X - this.Q, Math.abs(i11));
            u();
        }
    }

    void N(@NonNull SeekBar seekBar) {
        int progress = this.Q + seekBar.getProgress();
        if (progress != this.N) {
            if (a(Integer.valueOf(progress))) {
                M(progress, false);
            } else {
                seekBar.setProgress(this.N - this.Q);
                O(this.N);
            }
        }
    }

    void O(int i11) {
        TextView textView = this.f7883s1;
        if (textView != null) {
            textView.setText(String.valueOf(i11));
        }
    }

    @Override // androidx.preference.Preference
    protected Object y(@NonNull TypedArray typedArray, int i11) {
        return Integer.valueOf(typedArray.getInt(i11, 0));
    }

    public SeekBarPreference(@NonNull Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SeekBarPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f57015h);
    }
}
