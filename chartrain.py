import os
import numpy as np
from skimage.io import imread
from skimage.color import rgb2gray
from skimage.transform import resize
from skimage.feature import hog
from sklearn.svm import LinearSVC
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler
import joblib

def load_images(folder, size=(28, 28)):
    X, y = [], []
    for label in os.listdir(folder):
        path = os.path.join(folder, label)
        if not os.path.isdir(path):
            continue
        for fname in os.listdir(path):
            img_path = os.path.join(path, fname)
            if not fname.lower().endswith((".jpg", ".jpeg", ".png")):
                print(f"⚠️ Skipping non-image file: {img_path}")
                continue
            try:
                img = imread(img_path)
                if img.ndim == 3:
                    img = rgb2gray(img)
                img = resize(img, size)
                feat = hog(img, pixels_per_cell=(4, 4))
                X.append(feat)
                y.append(label)
            except Exception as e:
                print(f"⚠️ Skipping unreadable file: {img_path} ({e})")
                continue
    print(f"✅ Loaded {len(X)} images from {folder}")
    return np.array(X), np.array(y)

# ✅ Use correct dataset path (see below)
X, y = load_images("dataset")

clf = make_pipeline(StandardScaler(), LinearSVC(max_iter=10000))
clf.fit(X, y)
joblib.dump(clf, "char_svm.pkl")
print("✅ Character recognition model saved as char_svm.pkl")
