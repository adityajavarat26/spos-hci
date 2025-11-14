# train.py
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

def load_images(folder, size=(64, 64)):
    X, y = [], []
    for label in os.listdir(folder):
        path = os.path.join(folder, label)
        if not os.path.isdir(path):
            continue

        print(f"Loading images for: {label}")

        for fname in os.listdir(path):
            img_path = os.path.join(path, fname)
            try:
                img = imread(img_path)
                if img.ndim == 3:
                    img = rgb2gray(img)

                img = resize(img, size)
                feat = hog(img, pixels_per_cell=(8, 8))

                X.append(feat)
                y.append(label)

            except Exception as e:
                print(f"❌ Error reading {img_path}: {e}")

    return np.array(X), np.array(y)


# Load dataset
X, y = load_images("dataset")

print(f"\n✅ Total images loaded: {len(X)}")
print(f"✅ Classes found: {set(y)}")

if len(set(y)) < 2:
    raise ValueError("❌ ERROR: Need AT LEAST 2 pattern folders inside dataset/")

# Train model
clf = make_pipeline(StandardScaler(), LinearSVC(max_iter=10000))
clf.fit(X, y)

# Save model
joblib.dump(clf, "pattern_svm.pkl")
print("\n🎉 Pattern recognition model saved as pattern_svm.pkl")
