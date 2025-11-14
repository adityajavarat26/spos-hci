
#train.py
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
def load_images(folder, size=(64,64)):
X, y = [], []
for label in os.listdir(folder):
path = os.path.join(folder, label)
if not os.path.isdir(path): continue
for fname in os.listdir(path):
img = imread(os.path.join(path, fname))
if img.ndim==3:
img = rgb2gray(img)
img = resize(img, size)
feat = hog(img, pixels_per_cell=(8,8))
X.append(feat)
y.append(label)
return np.array(X), np.array(y)
X, y = load_images("gestures")
clf = make_pipeline(StandardScaler(), LinearSVC(max_iter=10000))
clf.fit(X, y)
joblib.dump(clf, "gesture_svm.pkl")
print("✅ Gesture model trained and saved as gesture_svm.pkl")
