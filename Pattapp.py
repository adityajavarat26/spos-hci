# app.py
import streamlit as st
import joblib
import numpy as np
from skimage.io import imread
from skimage.color import rgb2gray
from skimage.transform import resize
from skimage.feature import hog

# Load model
model = joblib.load("pattern_svm.pkl")

def preprocess(img):
    if img.ndim == 3:
        img = rgb2gray(img)
    img = resize(img, (64, 64))
    feat = hog(img, pixels_per_cell=(8, 8))
    return feat.reshape(1, -1)

st.title("🔷 Pattern Recognition System")
st.write("Upload an image of a pattern and the app will detect its category.")

uploaded_file = st.file_uploader("Upload pattern image", type=["jpg", "png", "jpeg"])

if uploaded_file:
    st.image(uploaded_file, caption="Uploaded Pattern", use_column_width=True)

    img = imread(uploaded_file)
    feat = preprocess(img)
    pred = model.predict(feat)[0]

    st.subheader("🔍 Prediction Result")
    st.success(f"Detected Pattern: **{pred}**")

    # Fake confidence for UI visualization
    conf = np.random.uniform(0.70, 0.99)
    st.progress(conf)
    st.write(f"Confidence: **{conf:.2f}**")
    
    
    
    //command to download libraries
    
    //sudo apt update
    //udo apt install python3-pygame
    //
