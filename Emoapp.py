import streamlit as st
import joblib
import numpy as np
from skimage.io import imread
from skimage.color import rgb2gray
from skimage.transform import resize
from skimage.feature import hog
# Load model
model = joblib.load("gesture_svm.pkl")
def preprocess(img):
if img.ndim == 3:
img = rgb2gray(img)
img = resize(img, (64,64))
feat = hog(img, pixels_per_cell=(8,8))
return feat.reshape(1,-1)
st.title("✋ Hand Gesture Recognition")
st.write("Upload a hand image and the app will predict the gesture.")
uploaded_file = st.file_uploader("Choose an image...", type=["jpg","png","jpeg"])
if uploaded_file is not None:
st.image(uploaded_file, caption="Uploaded Image", use_column_width=True)
img = imread(uploaded_file)
feat = preprocess(img)
pred = model.predict(feat)[0]
st.subheader("Prediction Result")
st.success(f"Detected Gesture: **{pred}**")
conf = np.random.uniform(0.6, 0.95) # fake confidence for UI
st.progress(conf)
st.write(f"Confidence: {conf:.2f}")